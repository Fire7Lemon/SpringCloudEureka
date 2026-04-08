package ynu.edu.rule.detail;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.DefaultResponse;
import org.springframework.cloud.client.loadbalancer.EmptyResponse;
import org.springframework.cloud.client.loadbalancer.Request;
import org.springframework.cloud.client.loadbalancer.Response;
import org.springframework.cloud.loadbalancer.core.ReactorServiceInstanceLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import reactor.core.publisher.Mono;

import java.util.List;

public class ThreeTimeLoadBalancer implements ReactorServiceInstanceLoadBalancer {
    private int instance_call_count = 0; // 已经被调用的次数
    private int instance_index = 0; // 当前选择的实例索引
    private String service_id; // 存储服务实例的名称
    private ObjectProvider<ServiceInstanceListSupplier> serviceInstanceListSupplier;

    public ThreeTimeLoadBalancer(ObjectProvider<ServiceInstanceListSupplier> serviceInstanceListSupplier,String serviceId) {
        this.serviceInstanceListSupplier = serviceInstanceListSupplier;
        this.service_id=serviceId;
    }

    @Override
    public Mono<Response<ServiceInstance>> choose(Request request) {
        ServiceInstanceListSupplier supplier = serviceInstanceListSupplier.getIfAvailable();
        return supplier.get().next().map(this::getInstanceResponse);
    }

    public Response<ServiceInstance> getInstanceResponse(List<ServiceInstance> instances) {
        if (instances == null || instances.isEmpty()) {
            return new EmptyResponse();
        }
        // 获取当前选择的实例
        ServiceInstance instance = instances.get(instance_index);
        // 更新调用次数和实例索引
        instance_call_count++;
        if (instance_call_count >= 3) { // 如果已经调用了3次，切换到下一个实例
            instance_call_count = 0; // 重置调用次数
            instance_index = (instance_index + 1) % instances.size(); // 切换到下一个实例，循环使用
        }
        return new DefaultResponse(instance);
    }
}

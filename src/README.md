

对于自研的存储系统， 需要开发相对应的 kubernetes rovisioner 插件
我们称之为nublox provisioner，基于go 语言开发，监听 pvc 的 创建， 删除等事件
然后调用后端的调度服务，选择合适的 storage service provider ， 来执行pv 的创建， 删除等操作

调度服务是使用 spring boot 开发的， 部署在 kubernetes 平台上， 主要的功能

根据pvc 中定义的 capability 和 capacity， 从后端众多的 storage service cluster 中， 选择出一个最合适的
sorage service provider， 然后在该storage service provider 上面执行 pv 的创建， 删除等等操作


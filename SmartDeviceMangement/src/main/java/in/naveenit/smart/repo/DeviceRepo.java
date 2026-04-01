package in.naveenit.smart.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.naveenit.smart.entity.Device;

public interface DeviceRepo  extends JpaRepository<Device, String> {

}

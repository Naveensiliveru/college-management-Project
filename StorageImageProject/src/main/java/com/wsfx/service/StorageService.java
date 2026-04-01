package com.wsfx.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.wsfx.entity.ImageEntity;
import com.wsfx.repo.StorageRepository;

@Service
public class StorageService {
	@Autowired
	 private StorageRepository  repo;
	
	 public  String uploadImage(MultipartFile file) {
		  repo.save(ImageEntity.builder()
				  .name(file.getOriginalFilename())
				  .type(file.getContentType));
		  
		   if(imageEntity !=null) {
			  return "fileUpload successfully:"+file.getOriginalFilename();			   
		 
	 }
		   return null;
	 
	 

}
	 
	  public byte[] downloadImage(String file)
	 
	 

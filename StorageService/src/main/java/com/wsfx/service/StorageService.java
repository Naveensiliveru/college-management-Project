package com.wsfx.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.wsfx.entity.ImageData;
import com.wsfx.repo.StorageRepository;
import com.wsfx.utils.ImageUtils;

@Service
public class StorageService {
	@Autowired
	 private   StorageRepository repo;
	
	 public String uploadImage( MultipartFile file){
		  ImageData imageData = repo.save(ImageData.builder().name(file.getOriginalFilename()).type(file.getContentType())
				.imageData(ImageUtils.compressImage(file.getBytes())).build());
		 
		  if(imageData!=null) {
			  return "file uploaded sucessfully"+file.getOriginalFilename();
		  }
		  return null;
	 }
	 public  byte[] downloadimage(String file) {
		 Optional<ImageData> dbImageData =repo.findByName(file);
		  byte[] images=ImageUtils.decompressImage(dbImageData. get().getImageData());
		 return   images;
	 }
	

}

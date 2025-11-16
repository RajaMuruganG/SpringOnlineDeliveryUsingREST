package com.restuarantapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.restuarantapp.mapper.ModelMapperConfig;
import com.restuarantapp.model.Brand;
import com.restuarantapp.model.BrandRequest;
import com.restuarantapp.model.BrandRespone;
import com.restuarantapp.repo.IBrandRepo;

@Service
@Transactional
public class BrandServiceImpl implements IBrandService {

	@Autowired
	IBrandRepo brandRepo;

	@Autowired
	ModelMapperConfig mapperConfig;

	@Override
	public void createBrand(BrandRequest brandDto) {
		brandRepo.save(mapperConfig.toBrandEnity(brandDto));
	}

	@Override
	public void createMoreThanOneBrand(List<BrandRequest> brands) {
		brandRepo.saveAll(brands.stream().map(bt -> mapperConfig.toBrandEnity(bt)).toList());

	}

	@Override
	public List<BrandRespone> getAllBrands() {
		return brandRepo.findAll().stream().map(brand -> mapperConfig.toBrandResponse(brand)).toList();
	}

	@Override
	public void updateBrand(BrandRequest brandReq, Integer brandId) {
		Brand brand = new Brand();
		brand.setBrandName(brandReq.getBrandName());
		brand.setBrandId(brandId);
		brandRepo.save(brand);
	}

	@Override
	public void deletBrand(Integer brandId) {
		brandRepo.deleteById(brandId);
	}

}

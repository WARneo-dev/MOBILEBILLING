package com.ss.mobile.billing.service;

	import org.springframework.stereotype.Service;


	/**
	 * <h1> Infinite Computer Solutions </h1>
	 * @author Vivek S Rawat
	 * @since July 19, 2023
	 */

	@Service
	public class GenerateQRCodeService extends GenerateQRCodeServiceImpl {

		public void setValue(String paramater) {
			this.parameter = paramater;
		}
	}


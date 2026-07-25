package com.ss.mobile.billing.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ss.mobile.billing.model.ConsMrMtrTModel;
import com.ss.mobile.billing.model.MeterObservationsMModel;
import com.ss.mobile.billing.model.MeterObservationsTModel;
import com.ss.mobile.billing.repository.MeterObservationsMRepository;
import com.ss.mobile.billing.service.ConsMrMtrTService;
import com.ss.mobile.billing.service.DmsUploadService;
import com.ss.mobile.billing.service.MeterObservationsTService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * <h1>Infinite Computer Solutions</h1>
 * 
 * @author Vivek S Rawat
 * @since June 01, 2023
 */

@RestController
@RequestMapping("/api/v1/meter/observations")
@Slf4j
@RequiredArgsConstructor
public class ObservationController {

	private final MeterObservationsMRepository meterObserMRepo;

	private final MeterObservationsTService meterObservationsTService;

	private final ConsMrMtrTService consMrMtrTService;

	private final DmsUploadService dmsUploadService;

	@GetMapping
	public ResponseEntity<?> getAllDetails() {

		log.info("Request for get all meter observations details");

		try {
			List<MeterObservationsMModel> meterObservationsM = meterObserMRepo.findAllByDisplayFlag("Y");
			if (!meterObservationsM.isEmpty()) {
				return ResponseEntity.ok(meterObservationsM);
			} else {
				return new ResponseEntity<>(meterObservationsM, HttpStatus.NOT_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
		}
	}

	@GetMapping("/dashboard")
	public ResponseEntity<?> getAllDetailsForDashBoard() {

		log.info("Request for get all meter observations details");

		try {
			List<MeterObservationsMModel> meterObservationsM = meterObserMRepo.findAll();
			if (!meterObservationsM.isEmpty()) {
				return ResponseEntity.ok(meterObservationsM);
			} else {
				return new ResponseEntity<>(meterObservationsM, HttpStatus.NOT_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
		}
	}

	@PostMapping("/meterObservationsconfig")
	public ResponseEntity<?> saveMeterObservationsconfig(@RequestBody MeterObservationsMModel meterObservationsMModel) {

		log.info("Save meter observations Configuration");

		Map<String, Object> responseData = new HashMap<String, Object>();

		try {

			meterObserMRepo.save(meterObservationsMModel);

			responseData.put("status", 201);
			responseData.put("statusmsg", "meter observations Configuration save successfully");
			return new ResponseEntity<>(responseData, HttpStatus.CREATED);

		} catch (Exception e) {
			e.printStackTrace();
			responseData.put("status", 417);
			responseData.put("statusmsg", e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.EXPECTATION_FAILED);
		}

	}

	@DeleteMapping("/meterObservationsconfig/{id}")
	public ResponseEntity<?> deleteMeterObservationsconfig(@PathVariable Long id) {

		log.info("delete meter observations Configuration");

		Map<String, Object> responseData = new HashMap<String, Object>();

		try {
			MeterObservationsMModel meterObservationsMModel = meterObserMRepo.findById(id)
					.orElseThrow(() -> new Exception("Details not found"));
			meterObservationsMModel.setRecordStatus(0);
			meterObserMRepo.save(meterObservationsMModel);

			responseData.put("status", 200);
			responseData.put("statusmsg", "meter observations configuration deleted successfully");
			return new ResponseEntity<>(responseData, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			responseData.put("status", 204);
			responseData.put("statusmsg", e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.NO_CONTENT);
		}
	}

	@GetMapping("/consMtrObservationDetails/{offSet}/{pageSize}")
	public ResponseEntity<?> getAllMeterObservationsDetails(@PathVariable int offSet, @PathVariable int pageSize,
			String meterReaderId, String date) {

		log.info("Get all consumer's meter observations details");

		try {

			String[] splitMonthYear = date.split("/");
			String month = String.format("%02d", Integer.parseInt(splitMonthYear[0]));
			date = month + "/" + splitMonthYear[1];

			Page<MeterObservationsTModel> meterObservations = meterObservationsTService
					.findMeterObservationsWithPagination(offSet, pageSize, meterReaderId, date);

			if (!meterObservations.isEmpty()) {
				return ResponseEntity.ok(meterObservations);
			} else {
				return new ResponseEntity<>(meterObservations, HttpStatus.NOT_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
		}
	}

	@PostMapping("/saveConsumerInfo")
	public ResponseEntity<?> saveMeterObservationsDetails(
			@ModelAttribute MeterObservationsTModel meterObservationsTModel, @RequestParam("file") MultipartFile file) {

		Map<String, String> responseData = new HashMap<String, String>();

		log.info("Save consumer's meter observations details");

		try {

			if (meterObservationsTModel.getConsumerNo() == null || meterObservationsTModel.getConsumerNo().isBlank()) {
				responseData.put("status", "ERROR");
				responseData.put("statusmsg", "ConsumerNo parameter should not be empty");
				return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			} else if (file == null || file.isEmpty()) {
				throw new Exception("file should not be empty");
			} else if (!isImageFile(file)) {
				throw new Exception("Only image files (PNG, JPG, JPEG, GIF) are allowed.");
			}

			Calendar cal = Calendar.getInstance();
			cal.setTime(new Date());

			String month = String.format("%02d", cal.get(Calendar.MONTH) + 1);

			String inputFile = meterObservationsTModel.getConsumerNo() + "_" + month + "-" + cal.get(Calendar.YEAR)
					+ ".PNG";

			String createFolder = dmsUploadService.createFolder("MeterObservationImg");

			String imageId = dmsUploadService.uploadDocumnetByPath(createFolder, inputFile, file);
			meterObservationsTModel.setImageId(imageId);

			meterObservationsTService.saveMeterObservations(meterObservationsTModel);

			responseData.put("status", "success");
			responseData.put("statusmsg", "consumer info save successfully");
			return new ResponseEntity<>(responseData, HttpStatus.CREATED);

		} catch (Exception e) {
			e.printStackTrace();
			responseData.put("status", "ERROR");
			responseData.put("statusmsg", e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.EXPECTATION_FAILED);
		}
	}

	@GetMapping("/downloadMeterObservationsImage/{id}")
	public ResponseEntity<?> downlaodMeterObservationsImage(@PathVariable Long id) {

		Map<String, String> responseData = new HashMap<String, String>();

		log.info("Downlaod Meter Observations Image");

		try {

			MeterObservationsTModel meterObservationsTModel = meterObservationsTService.findMeterObservationsById(id);

			String mtrImageId = meterObservationsTModel.getImageId();

			ResponseEntity<?> downloadedImage = dmsUploadService.downloadDocumnetByUuid(mtrImageId);

			return downloadedImage;

		} catch (Exception e) {
			e.printStackTrace();
			responseData.put("status", "ERROR");
			responseData.put("statusmsg", e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.EXPECTATION_FAILED);
		}
	}

	/*
	 * given below services is used for to save, get, update and delete details of
	 * consumer MR meter details
	 */

	@PostMapping("/consMrMtrDetails")
	public ResponseEntity<?> saveConsMrMtrDetails(@ModelAttribute ConsMrMtrTModel consMrMtrTModel,
			@RequestParam("date") @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate date,
			@RequestParam("file1") MultipartFile file1, @RequestParam("file2") MultipartFile file2,
			@RequestParam("file3") MultipartFile file3) {

		Map<String, String> responseData = new HashMap<String, String>();
		String imageIds = "";

		log.info("Save consumer-MR meter details");

		consMrMtrTModel.setRdgDate(date.atTime(LocalTime.MIDNIGHT));

		try {

			if ((file1 == null || file1.isEmpty()) && (file2 == null || file2.isEmpty()) && (file3 == null || file3.isEmpty())) {
				throw new Exception("files should not be empty");
			} else if (consMrMtrTModel.getConsId() == null || consMrMtrTModel.getConsId().isBlank()) {
				throw new Exception("consId should not be empty");
			} else if (!isImageFile(file1) || !isImageFile(file2) || !isImageFile(file3)) {
	            throw new Exception("Only image files (PNG, JPG, JPEG, GIF) are allowed.");
	        }

			Calendar cal = Calendar.getInstance();
			cal.setTime(new Date());

			String month = String.format("%02d", cal.get(Calendar.MONTH) + 1);

			MultipartFile[] fileArr = { file1, file2, file3 };

			String createFolder = dmsUploadService.createFolder("ConsMrMtrImg");

			for (int i = 0; i < fileArr.length; i++) {

				MultipartFile file = fileArr[i];

				if (file != null && !file.isEmpty()) {

					try {

						String inputFile = consMrMtrTModel.getConsId() + "_" + month + "-" + cal.get(Calendar.YEAR)
								+ "_" + (i + 1) + ".PNG";

						String imageId = dmsUploadService.uploadDocumnetByPath(createFolder, inputFile, file);

						if (i == 0) {
							imageIds = imageId;
						} else {
							imageIds += "," + imageId;
						}

					} catch (Exception e) {
					}
				}
			}
			consMrMtrTModel.setMtrImageId(imageIds);
			consMrMtrTService.saveConsMrMtr(consMrMtrTModel);

			responseData.put("status", "success");
			responseData.put("statusmsg", "consumer info save successfully");
			return new ResponseEntity<>(responseData, HttpStatus.CREATED);

		} catch (Exception e) {
			e.printStackTrace();
			responseData.put("status", "ERROR");
			responseData.put("statusmsg", e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.EXPECTATION_FAILED);
		}
	}

	@GetMapping("/consMrMtrDetails/{offSet}/{pageSize}")
	public ResponseEntity<?> getAllConsMrMtrDetails(@PathVariable int offSet, @PathVariable int pageSize,
			String meterReaderId, String date) {

		log.info("Get all consumer-MR meter details");

		try {
			String[] splitMonthYear = date.split("/");
			String month = String.format("%02d", Integer.parseInt(splitMonthYear[0]));
			date = month + "/" + splitMonthYear[1];

			Page<ConsMrMtrTModel> consumerMrMeters = consMrMtrTService.findConsMrMtrWithPagination(offSet, pageSize,
					meterReaderId, date);

			if (!consumerMrMeters.isEmpty()) {
				return ResponseEntity.ok(consumerMrMeters);
			} else {
				return new ResponseEntity<>(consumerMrMeters, HttpStatus.NOT_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
		}
	}

	/* given below service used to download Images by UUID of Open-KM */

	@GetMapping("/downloadImage/{id}")
	public ResponseEntity<?> downloadConsMrMtrImage(@PathVariable String id) {

		Map<String, String> responseData = new HashMap<String, String>();

		log.info("Downlaod LoadEnhancement Excess Demand Image");

		try {
			String mtrImageId = id;

			ResponseEntity<?> downloadedImage = dmsUploadService.downloadDocumnetByUuid(mtrImageId);

			return downloadedImage;

		} catch (Exception e) {
			e.printStackTrace();
			responseData.put("status", "ERROR");
			responseData.put("statusmsg", e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.EXPECTATION_FAILED);
		}
	}

	private boolean isImageFile(MultipartFile file) {
		String contentType = file.getContentType();
		if (contentType != null) {
			return contentType.startsWith("image/");
		}
		return false;
	}

}

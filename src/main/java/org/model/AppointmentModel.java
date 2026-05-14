package org.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentModel {
	private int aid;
	private int pid;
	private int did;
	private String adate;
	private String slotTime;
	private String symptoms;
	private String status;


}

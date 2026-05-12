package org.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DoctorModel {
	private int id;
    private String name;
    private String specialization;
    private String mobile;
    private String email;
    private int fees;

}

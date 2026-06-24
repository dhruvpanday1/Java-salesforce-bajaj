package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequestDto;
import com.bajaj.bfhl.dto.BfhlResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${bfhl.user.name:john_doe}")
    private String fullName;

    @Value("${bfhl.user.dob:17091999}")
    private String dob;

    @Value("${bfhl.user.email:john@xyz.com}")
    private String email;

    @Value("${bfhl.user.roll-number:ABCD123}")
    private String rollNumber;

    @Override
    public BfhlResponseDto processData(BfhlRequestDto requestDto) {
        BfhlResponseDto response = new BfhlResponseDto();
        
        // Construct user_id in the format: {full_name_ddmmyyyy} in lowercase
        String userId = (fullName != null ? fullName.toLowerCase().trim() : "") 
                + "_" 
                + (dob != null ? dob.trim() : "");
        
        response.setUserId(userId);
        response.setEmail(email);
        response.setRollNumber(rollNumber);

        List<String> data = requestDto.getData();
        if (data == null) {
            response.setSuccess(true);
            response.setEvenNumbers(new ArrayList<>());
            response.setOddNumbers(new ArrayList<>());
            response.setAlphabets(new ArrayList<>());
            response.setSpecialCharacters(new ArrayList<>());
            response.setSum("0");
            response.setConcatString("");
            return response;
        }

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;
        
        StringBuilder alphabeticBuilder = new StringBuilder();

        for (String item : data) {
            if (item == null) {
                continue;
            }
            
            // Collect all alphabetical characters present in the input for concat_string
            for (int i = 0; i < item.length(); i++) {
                char c = item.charAt(i);
                if (Character.isLetter(c)) {
                    alphabeticBuilder.append(c);
                }
            }

            // Categorize the item
            if (item.matches("^[+-]?\\d+$")) {
                try {
                    long val = Long.parseLong(item);
                    sum += val;
                    if (val % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                } catch (NumberFormatException e) {
                    specialCharacters.add(item);
                }
            } else if (item.matches("^[a-zA-Z]+$")) {
                alphabets.add(item.toUpperCase());
            } else {
                specialCharacters.add(item);
            }
        }

        // Generate concat_string: reversed order, alternating caps (starting with Uppercase)
        String reversed = alphabeticBuilder.reverse().toString();
        StringBuilder alternatingCaps = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                alternatingCaps.append(Character.toUpperCase(c));
            } else {
                alternatingCaps.append(Character.toLowerCase(c));
            }
        }

        response.setSuccess(true);
        response.setEvenNumbers(evenNumbers);
        response.setOddNumbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcatString(alternatingCaps.toString());

        return response;
    }
}

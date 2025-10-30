package eu.xfsc.train.tcr.server.model;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DNSVerificationResult {

	private Set<String> didSet;
	private AtomicBoolean dnsStatus;
}



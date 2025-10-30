package eu.xfsc.train.tcr.server.exception;

public class VerificationException extends TrainException {

	

	public VerificationException(String message) {
		super(message);	
	}
	public VerificationException(Throwable cause) {
		super(cause);
	}

	public VerificationException(String message, Throwable cause) {
		super(message, cause);
	}
	

}


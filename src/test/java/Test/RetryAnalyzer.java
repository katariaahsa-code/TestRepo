package Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class RetryAnalyzer implements IAnnotationTransformer {

	@Override
	public void transform(ITestAnnotation arg0, Class testClass, Constructor testConstructor, Method testMethod) {
		// TODO Auto-generated method stub
		
		
		arg0.setRetryAnalyzer(Retry.class);
		
	}

}

/**
 */
package org.polarsys.chess.chessmlprofile.CAFT.Levels.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.polarsys.chess.chessmlprofile.CAFT.Levels.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class LevelsFactoryImpl extends EFactoryImpl implements LevelsFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static LevelsFactory init() {
		try {
			LevelsFactory theLevelsFactory = (LevelsFactory)EPackage.Registry.INSTANCE.getEFactory(LevelsPackage.eNS_URI);
			if (theLevelsFactory != null) {
				return theLevelsFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new LevelsFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LevelsFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case LevelsPackage.ASIL: return createASIL();
			case LevelsPackage.CAL: return createCAL();
			case LevelsPackage.SIL: return createSIL();
			case LevelsPackage.DAL: return createDAL();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case LevelsPackage.ASIL_KIND:
				return createASILKindFromString(eDataType, initialValue);
			case LevelsPackage.CAL_KIND:
				return createCALKindFromString(eDataType, initialValue);
			case LevelsPackage.SIL_KIND:
				return createSILKindFromString(eDataType, initialValue);
			case LevelsPackage.DAL_KIND:
				return createDALKindFromString(eDataType, initialValue);
			case LevelsPackage.SEVERITY_KIND:
				return createSeverityKindFromString(eDataType, initialValue);
			case LevelsPackage.EXPOSURE_KIND:
				return createExposureKindFromString(eDataType, initialValue);
			case LevelsPackage.CONTROLLABILITY_KIND:
				return createControllabilityKindFromString(eDataType, initialValue);
			case LevelsPackage.DO178C_SEVERITY_KIND:
				return createDO178CSeverityKindFromString(eDataType, initialValue);
			case LevelsPackage.DO178C_LIKELIHOOD_KIND:
				return createDO178CLikelihoodKindFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case LevelsPackage.ASIL_KIND:
				return convertASILKindToString(eDataType, instanceValue);
			case LevelsPackage.CAL_KIND:
				return convertCALKindToString(eDataType, instanceValue);
			case LevelsPackage.SIL_KIND:
				return convertSILKindToString(eDataType, instanceValue);
			case LevelsPackage.DAL_KIND:
				return convertDALKindToString(eDataType, instanceValue);
			case LevelsPackage.SEVERITY_KIND:
				return convertSeverityKindToString(eDataType, instanceValue);
			case LevelsPackage.EXPOSURE_KIND:
				return convertExposureKindToString(eDataType, instanceValue);
			case LevelsPackage.CONTROLLABILITY_KIND:
				return convertControllabilityKindToString(eDataType, instanceValue);
			case LevelsPackage.DO178C_SEVERITY_KIND:
				return convertDO178CSeverityKindToString(eDataType, instanceValue);
			case LevelsPackage.DO178C_LIKELIHOOD_KIND:
				return convertDO178CLikelihoodKindToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASIL createASIL() {
		ASILImpl asil = new ASILImpl();
		return asil;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CAL createCAL() {
		CALImpl cal = new CALImpl();
		return cal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SIL createSIL() {
		SILImpl sil = new SILImpl();
		return sil;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DAL createDAL() {
		DALImpl dal = new DALImpl();
		return dal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ASILKind createASILKindFromString(EDataType eDataType, String initialValue) {
		ASILKind result = ASILKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertASILKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CALKind createCALKindFromString(EDataType eDataType, String initialValue) {
		CALKind result = CALKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertCALKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SILKind createSILKindFromString(EDataType eDataType, String initialValue) {
		SILKind result = SILKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertSILKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DALKind createDALKindFromString(EDataType eDataType, String initialValue) {
		DALKind result = DALKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertDALKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SeverityKind createSeverityKindFromString(EDataType eDataType, String initialValue) {
		SeverityKind result = SeverityKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertSeverityKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ExposureKind createExposureKindFromString(EDataType eDataType, String initialValue) {
		ExposureKind result = ExposureKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertExposureKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ControllabilityKind createControllabilityKindFromString(EDataType eDataType, String initialValue) {
		ControllabilityKind result = ControllabilityKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertControllabilityKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DO178CSeverityKind createDO178CSeverityKindFromString(EDataType eDataType, String initialValue) {
		DO178CSeverityKind result = DO178CSeverityKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertDO178CSeverityKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DO178CLikelihoodKind createDO178CLikelihoodKindFromString(EDataType eDataType, String initialValue) {
		DO178CLikelihoodKind result = DO178CLikelihoodKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertDO178CLikelihoodKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LevelsPackage getLevelsPackage() {
		return (LevelsPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static LevelsPackage getPackage() {
		return LevelsPackage.eINSTANCE;
	}

} //LevelsFactoryImpl

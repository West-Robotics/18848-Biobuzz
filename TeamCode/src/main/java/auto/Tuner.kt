package auto

import com.pedropathing.revhub.drivetrains.Mecanum
import com.pedropathing.revhub.drivetrains.MecanumConfig
import com.pedropathing.revhub.localizers.PinpointConfig
import com.pedropathing.revhub.localizers.PinpointLocalizer
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit

object PedroConstants {

    fun createMecanumConfig(): MecanumConfig {
        return MecanumConfig { config ->
            config.frontLeftName.set("fL")
            config.frontRightName.set("fR")
            config.backLeftName.set("bL")
            config.backRightName.set("bR")
            config.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE)
            config.frontRightDirection.set(DcMotorSimple.Direction.FORWARD)
            config.backLeftDirection.set(DcMotorSimple.Direction.REVERSE)
            config.backRightDirection.set(DcMotorSimple.Direction.FORWARD)
        }
    }

    fun createPinpointConfig(): PinpointConfig {
        return PinpointConfig { config ->
            config.name.set("pinpoint")
            config.xPodOffset.set(-84.0)
            config.yPodOffset.set(-168.0)
            config.offsetUnits.set(DistanceUnit.MM)
            config.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            config.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            config.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
        }
    }

    fun createDrivetrain(hardwareMap: HardwareMap): Mecanum {
        return Mecanum(hardwareMap, createMecanumConfig())
    }

    fun createLocalizer(hardwareMap: HardwareMap): PinpointLocalizer {
        return PinpointLocalizer(hardwareMap, createPinpointConfig())
    }
}
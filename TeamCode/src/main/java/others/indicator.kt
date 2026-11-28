package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.PwmControl
import com.qualcomm.robotcore.hardware.ServoImplEx

class Indicator(hardwareMap: HardwareMap) {

    private val servo: ServoImplEx = hardwareMap.get(ServoImplEx::class.java, "indicator")

    
}
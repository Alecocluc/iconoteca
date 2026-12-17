package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Spaceship: ImageVector
    get() {
        if (_Spaceship != null) {
            return _Spaceship!!
        }
        _Spaceship = ImageVector.Builder(
            name = "Spaceship",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9997f, 1.2529f)
                curveToRelative(1.0445f, 0f, 1.956f, 0.5689f, 2.441f, 1.4125f)
                lineToRelative(4.5883f, 7.9314f)
                lineToRelative(4.45f, 7.6915f)
                curveToRelative(0.0466f, 0.074f, 0.2105f, 0.3585f, 0.27f, 0.4938f)
                curveToRelative(0.2216f, 0.4677f, 0.2505f, 0.9472f, 0.251f, 1.1595f)
                curveToRelative(0f, 1.5496f, -1.2587f, 2.8056f, -2.8116f, 2.8056f)
                curveToRelative(-0.2949f, 0f, -0.579f, -0.045f, -0.8457f, -0.129f)
                lineToRelative(-7.9011f, -2.6061f)
                arcToRelative(1.406f, 1.406f, 0f, false, false, -0.4413f, -0.0705f)
                arcToRelative(1.413f, 1.413f, 0f, false, false, -0.442f, 0.0705f)
                lineTo(3.658f, 22.6183f)
                lineToRelative(-0.1623f, 0.0456f)
                arcToRelative(2.8398f, 2.8398f, 0f, false, true, -0.6838f, 0.0831f)
                curveToRelative(-1.5531f, 0f, -2.8119f, -1.256f, -2.8119f, -2.8056f)
                curveToRelative(0.002f, -0.243f, 0.0234f, -0.5533f, 0.168f, -0.9578f)
                curveToRelative(0.0294f, -0.0911f, 0.0743f, -0.176f, 0.1115f, -0.264f)
                curveToRelative(0.0712f, -0.1487f, 0.1607f, -0.2875f, 0.2411f, -0.4313f)
                lineToRelative(4.4493f, -7.6916f)
                lineToRelative(4.5883f, -7.9313f)
                curveToRelative(0.485f, -0.8437f, 1.3971f, -1.4126f, 2.4416f, -1.4126f)
                close()
            }
        }.build()
        return _Spaceship!!
    }

@Suppress("ObjectPropertyName")
private var _Spaceship: ImageVector? = null

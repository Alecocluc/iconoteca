package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 215f)
                lineTo(215f, 17f)
                curveTo(225.9f, 6.1f, 240.6f, 0f, 256f, 0f)
                reflectiveCurveToRelative(30.1f, 6.1f, 41f, 17f)
                lineTo(495f, 215f)
                curveToRelative(10.9f, 10.9f, 17f, 25.6f, 17f, 41f)
                reflectiveCurveToRelative(-6.1f, 30.1f, -17f, 41f)
                lineTo(297f, 495f)
                curveToRelative(-10.9f, 10.9f, -25.6f, 17f, -41f, 17f)
                reflectiveCurveToRelative(-30.1f, -6.1f, -41f, -17f)
                lineTo(17f, 297f)
                curveTo(6.1f, 286.1f, 0f, 271.4f, 0f, 256f)
                reflectiveCurveToRelative(6.1f, -30.1f, 17f, -41f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null

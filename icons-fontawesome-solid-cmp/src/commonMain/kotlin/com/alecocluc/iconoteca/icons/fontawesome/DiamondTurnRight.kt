package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DiamondTurnRight: ImageVector
    get() {
        if (_DiamondTurnRight != null) {
            return _DiamondTurnRight!!
        }
        _DiamondTurnRight = ImageVector.Builder(
            name = "DiamondTurnRight",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215f, 17f)
                lineTo(17f, 215f)
                curveTo(6.1f, 225.9f, 0f, 240.6f, 0f, 256f)
                reflectiveCurveToRelative(6.1f, 30.1f, 17f, 41f)
                lineTo(215f, 495f)
                curveToRelative(10.9f, 10.9f, 25.6f, 17f, 41f, 17f)
                reflectiveCurveToRelative(30.1f, -6.1f, 41f, -17f)
                lineTo(495f, 297f)
                curveToRelative(10.9f, -10.9f, 17f, -25.6f, 17f, -41f)
                reflectiveCurveToRelative(-6.1f, -30.1f, -17f, -41f)
                lineTo(297f, 17f)
                curveTo(286.1f, 6.1f, 271.4f, 0f, 256f, 0f)
                reflectiveCurveToRelative(-30.1f, 6.1f, -41f, 17f)
                close()
                moveTo(385f, 257f)
                lineToRelative(-72f, 72f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(31f, -31f)
                lineToRelative(-78.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -39.8f, 32.2f, -72f, 72f, -72f)
                lineToRelative(78.1f, 0f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                close()
            }
        }.build()
        return _DiamondTurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondTurnRight: ImageVector? = null

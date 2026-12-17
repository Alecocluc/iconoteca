package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Glasses: ImageVector
    get() {
        if (_Glasses != null) {
            return _Glasses!!
        }
        _Glasses = ImageVector.Builder(
            name = "Glasses",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(143.3f, 96f)
                curveToRelative(-14f, 0f, -26.5f, 9.2f, -30.6f, 22.6f)
                lineTo(70.4f, 256f)
                lineTo(224f, 256f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(153.6f, 0f)
                lineToRelative(-42.3f, -137.4f)
                curveTo(459.2f, 105.2f, 446.8f, 96f, 432.7f, 96f)
                lineTo(400f, 96f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(32.7f, 0f)
                curveToRelative(42.1f, 0f, 79.4f, 27.5f, 91.8f, 67.8f)
                lineToRelative(45.4f, 147.5f)
                curveToRelative(4.1f, 13.2f, 6.1f, 26.9f, 6.1f, 40.7f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineToRelative(-64f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineToRelative(0f, -32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineToRelative(-64f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -13.8f, 2.1f, -27.5f, 6.1f, -40.7f)
                lineTo(51.5f, 99.8f)
                curveTo(63.9f, 59.5f, 101.1f, 32f, 143.3f, 32f)
                lineTo(176f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32.7f, 0f)
                close()
                moveTo(64f, 320f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(-128f, 0f)
                close()
                moveToRelative(416f, 96f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                close()
            }
        }.build()
        return _Glasses!!
    }

@Suppress("ObjectPropertyName")
private var _Glasses: ImageVector? = null

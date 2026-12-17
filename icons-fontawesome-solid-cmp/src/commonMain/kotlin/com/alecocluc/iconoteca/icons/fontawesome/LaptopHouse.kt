package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LaptopHouse: ImageVector
    get() {
        if (_LaptopHouse != null) {
            return _LaptopHouse!!
        }
        _LaptopHouse = ImageVector.Builder(
            name = "LaptopHouse",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 240f)
                lineToRelative(19.9f, 0f)
                curveToRelative(15.5f, 0f, 28.1f, -12.6f, 28.1f, -28.1f)
                curveToRelative(0f, -7.6f, -3.1f, -14.9f, -8.6f, -20.2f)
                lineTo(283.5f, -4.9f)
                curveTo(276.1f, -12f, 266.3f, -16f, 256f, -16f)
                reflectiveCurveToRelative(-20.1f, 4f, -27.5f, 11.1f)
                lineTo(24.6f, 191.7f)
                curveTo(19.1f, 197f, 16f, 204.3f, 16f, 211.9f)
                curveTo(16f, 227.4f, 28.6f, 240f, 44.1f, 240f)
                lineToRelative(19.9f, 0f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(85.7f, 0f)
                curveToRelative(7.4f, -6.6f, 16.4f, -11.4f, 26.3f, -14f)
                lineToRelative(0f, -130f)
                curveToRelative(0f, -5.5f, 0.7f, -10.9f, 2f, -16f)
                lineToRelative(-10f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                lineToRelative(144f, 0f)
                close()
                moveTo(352f, 352f)
                lineToRelative(160f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-160f, 0f)
                lineToRelative(0f, -128f)
                close()
                moveToRelative(-64f, -32f)
                lineToRelative(0f, 160f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(288f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-224f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
            }
        }.build()
        return _LaptopHouse!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopHouse: ImageVector? = null

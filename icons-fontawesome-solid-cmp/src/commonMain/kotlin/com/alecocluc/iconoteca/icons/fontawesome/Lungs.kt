package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Lungs: ImageVector
    get() {
        if (_Lungs != null) {
            return _Lungs!!
        }
        _Lungs = ImageVector.Builder(
            name = "Lungs",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 141.9f)
                lineToRelative(-32f, 19.2f)
                lineToRelative(0f, -116.7f)
                curveToRelative(0f, -24.5f, -19.9f, -44.4f, -44.4f, -44.4f)
                curveToRelative(-12.5f, 0f, -24.4f, 5.3f, -32.8f, 14.5f)
                lineToRelative(-26.4f, 29f)
                curveTo(42.9f, 160.8f, 0f, 271.8f, 0f, 387f)
                lineToRelative(0f, 30.5f)
                curveToRelative(0f, 52.2f, 42.3f, 94.5f, 94.5f, 94.5f)
                curveToRelative(22f, 0f, 43.7f, -5.1f, 63.4f, -15f)
                lineToRelative(5f, -2.5f)
                curveToRelative(37.4f, -18.7f, 61f, -56.9f, 61f, -98.8f)
                lineToRelative(0f, -128f)
                lineToRelative(64f, -38.4f)
                lineToRelative(64f, 38.4f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 41.8f, 23.6f, 80.1f, 61f, 98.8f)
                lineToRelative(5f, 2.5f)
                curveToRelative(19.7f, 9.8f, 41.4f, 15f, 63.4f, 15f)
                curveToRelative(52.2f, 0f, 94.5f, -42.3f, 94.5f, -94.5f)
                lineToRelative(0f, -6.2f)
                curveToRelative(0f, -111.1f, -36.7f, -219f, -104.4f, -307f)
                lineTo(428.9f, 48.7f)
                curveToRelative(-8.1f, -10.6f, -20.7f, -16.7f, -34f, -16.7f)
                curveToRelative(-23.7f, 0f, -42.9f, 19.2f, -42.9f, 42.9f)
                lineToRelative(0f, 118.2f)
                lineToRelative(-32f, -19.2f)
                lineToRelative(0f, -141.9f)
                close()
            }
        }.build()
        return _Lungs!!
    }

@Suppress("ObjectPropertyName")
private var _Lungs: ImageVector? = null

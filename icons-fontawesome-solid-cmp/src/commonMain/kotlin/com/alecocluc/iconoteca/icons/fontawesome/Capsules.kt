package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Capsules: ImageVector
    get() {
        if (_Capsules != null) {
            return _Capsules!!
        }
        _Capsules = ImageVector.Builder(
            name = "Capsules",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 112f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 112f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -112f)
                close()
                moveToRelative(-64f, 0f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 61.9f, 50.1f, 112f, 112f, 112f)
                reflectiveCurveToRelative(112f, -50.1f, 112f, -112f)
                lineToRelative(0f, -105.8f)
                lineToRelative(116.3f, 169.5f)
                curveToRelative(35.5f, 51.7f, 105.3f, 64.3f, 156f, 28.1f)
                reflectiveCurveToRelative(63f, -107.5f, 27.5f, -159.2f)
                lineTo(427.3f, 145.3f)
                curveToRelative(-35.5f, -51.7f, -105.3f, -64.3f, -156f, -28.1f)
                curveToRelative(-5.6f, 4f, -10.7f, 8.4f, -15.3f, 13.1f)
                lineToRelative(0f, -18.3f)
                curveTo(256f, 50.1f, 205.9f, 0f, 144f, 0f)
                reflectiveCurveTo(32f, 50.1f, 32f, 112f)
                close()
                moveTo(296.6f, 240.2f)
                curveToRelative(-16f, -23.3f, -10f, -55.3f, 11.9f, -71f)
                curveToRelative(21.2f, -15.1f, 50.5f, -10.3f, 66f, 12.2f)
                lineToRelative(67f, 97.6f)
                lineToRelative(-79.9f, 55.9f)
                lineToRelative(-65f, -94.8f)
                close()
            }
        }.build()
        return _Capsules!!
    }

@Suppress("ObjectPropertyName")
private var _Capsules: ImageVector? = null

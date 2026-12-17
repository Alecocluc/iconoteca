package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Stapler: ImageVector
    get() {
        if (_Stapler != null) {
            return _Stapler!!
        }
        _Stapler = ImageVector.Builder(
            name = "Stapler",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 299.3f)
                lineTo(640f, 432f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(64f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-352f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -116.6f)
                lineToRelative(-30.2f, -5.4f)
                curveToRelative(-19.6f, -3.5f, -33.8f, -20.5f, -33.8f, -40.4f)
                curveToRelative(0f, -8.9f, 2.9f, -17.5f, 8.2f, -24.6f)
                lineToRelative(35.6f, -47.5f)
                curveToRelative(32.8f, -43.8f, 84.4f, -69.6f, 139.1f, -69.6f)
                curveToRelative(27f, 0f, 53.6f, 6.3f, 77.8f, 18.4f)
                lineTo(586.9f, 213.5f)
                curveTo(619.5f, 229.7f, 640f, 263f, 640f, 299.3f)
                close()
                moveTo(448f, 304f)
                lineToRelative(0f, -16f)
                lineToRelative(-320f, -57.1f)
                lineToRelative(0f, 73.1f)
                lineToRelative(320f, 0f)
                close()
            }
        }.build()
        return _Stapler!!
    }

@Suppress("ObjectPropertyName")
private var _Stapler: ImageVector? = null

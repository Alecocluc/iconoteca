package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.K: ImageVector
    get() {
        if (_K != null) {
            return _K!!
        }
        _K = ImageVector.Builder(
            name = "K",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(311f, 86.3f)
                curveToRelative(12.3f, -12.7f, 12f, -32.9f, -0.7f, -45.2f)
                reflectiveCurveToRelative(-32.9f, -12f, -45.2f, 0.7f)
                curveTo(143.4f, 167.2f, 76.4f, 236.3f, 64f, 249f)
                lineTo(64f, 64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(0f, 46.3f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -107f)
                lineToRelative(64.7f, -66.7f)
                lineToRelative(133f, 192f)
                curveToRelative(10.1f, 14.5f, 30f, 18.1f, 44.5f, 8.1f)
                reflectiveCurveToRelative(18.1f, -30f, 8.1f, -44.5f)
                lineTo(174.1f, 227.4f)
                lineTo(311f, 86.3f)
                close()
            }
        }.build()
        return _K!!
    }

@Suppress("ObjectPropertyName")
private var _K: ImageVector? = null

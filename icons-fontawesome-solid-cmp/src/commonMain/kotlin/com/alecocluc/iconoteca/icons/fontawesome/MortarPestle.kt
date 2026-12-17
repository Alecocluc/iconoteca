package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MortarPestle: ImageVector
    get() {
        if (_MortarPestle != null) {
            return _MortarPestle!!
        }
        _MortarPestle = ImageVector.Builder(
            name = "MortarPestle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(504.3f, 11.1f)
                curveTo(493.3f, -1.6f, 474.5f, -3.7f, 461f, 6.2f)
                lineTo(252.3f, 160f)
                lineTo(397.3f, 160f)
                lineTo(502.6f, 54.6f)
                curveToRelative(11.8f, -11.8f, 12.6f, -30.8f, 1.6f, -43.5f)
                close()
                moveTo(32f, 192f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                curveToRelative(0f, 82.5f, 43.4f, 147.7f, 123.9f, 176.2f)
                curveToRelative(-11.1f, 13.9f, -19.4f, 30.3f, -23.9f, 48.1f)
                curveToRelative(-4.4f, 17.1f, 10.4f, 31.7f, 28.1f, 31.7f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32.4f, -14.6f, 28.1f, -31.7f)
                curveToRelative(-4.5f, -17.8f, -12.8f, -34.1f, -23.9f, -48.1f)
                curveToRelative(80.5f, -28.6f, 123.9f, -93.7f, 123.9f, -176.2f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 192f)
                close()
            }
        }.build()
        return _MortarPestle!!
    }

@Suppress("ObjectPropertyName")
private var _MortarPestle: ImageVector? = null

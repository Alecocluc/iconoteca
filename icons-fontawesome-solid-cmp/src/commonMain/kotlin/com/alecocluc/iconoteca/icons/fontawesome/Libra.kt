package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Libra: ImageVector
    get() {
        if (_Libra != null) {
            return _Libra!!
        }
        _Libra = ImageVector.Builder(
            name = "Libra",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 384f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(448f, 0f)
                close()
                moveTo(256f, 32f)
                curveToRelative(97.2f, 0f, 176f, 78.8f, 176f, 176f)
                curveToRelative(0f, 16.6f, -2.4f, 32.7f, -6.7f, 48f)
                lineToRelative(54.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-104.2f, 0f)
                curveToRelative(-11.8f, 0f, -22.7f, -6.5f, -28.2f, -16.9f)
                reflectiveCurveToRelative(-4.9f, -23.1f, 1.6f, -32.9f)
                curveToRelative(11.9f, -17.8f, 18.8f, -39.1f, 18.8f, -62.2f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                reflectiveCurveTo(144f, 146.1f, 144f, 208f)
                curveToRelative(0f, 23.1f, 6.9f, 44.4f, 18.8f, 62.2f)
                curveToRelative(6.6f, 9.8f, 7.2f, 22.5f, 1.6f, 32.9f)
                reflectiveCurveTo(148.1f, 320f, 136.2f, 320f)
                lineTo(32f, 320f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(54.8f, 0f)
                curveToRelative(-4.3f, -15.3f, -6.8f, -31.4f, -6.8f, -48f)
                curveToRelative(0f, -97.2f, 78.8f, -176f, 176f, -176f)
                close()
            }
        }.build()
        return _Libra!!
    }

@Suppress("ObjectPropertyName")
private var _Libra: ImageVector? = null

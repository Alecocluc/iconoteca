package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Crosshairs: ImageVector
    get() {
        if (_Crosshairs != null) {
            return _Crosshairs!!
        }
        _Crosshairs = ImageVector.Builder(
            name = "Crosshairs",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, -16f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 18.3f)
                curveToRelative(98.1f, 14f, 175.7f, 91.6f, 189.7f, 189.7f)
                lineToRelative(18.3f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-18.3f, 0f)
                curveToRelative(-14f, 98.1f, -91.6f, 175.7f, -189.7f, 189.7f)
                lineToRelative(0f, 18.3f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -18.3f)
                curveTo(157.9f, 463.7f, 80.3f, 386.1f, 66.3f, 288f)
                lineTo(48f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(18.3f, 0f)
                curveTo(80.3f, 125.9f, 157.9f, 48.3f, 256f, 34.3f)
                lineTo(256f, 16f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(131.2f, 288f)
                curveToRelative(12.7f, 62.7f, 62.1f, 112.1f, 124.8f, 124.8f)
                lineToRelative(0f, -12.8f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 12.8f)
                curveToRelative(62.7f, -12.7f, 112.1f, -62.1f, 124.8f, -124.8f)
                lineTo(432f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(12.8f, 0f)
                curveTo(432.1f, 161.3f, 382.7f, 111.9f, 320f, 99.2f)
                lineToRelative(0f, 12.8f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -12.8f)
                curveTo(193.3f, 111.9f, 143.9f, 161.3f, 131.2f, 224f)
                lineToRelative(12.8f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-12.8f, 0f)
                close()
                moveTo(288f, 208f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -96f)
                close()
            }
        }.build()
        return _Crosshairs!!
    }

@Suppress("ObjectPropertyName")
private var _Crosshairs: ImageVector? = null

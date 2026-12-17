package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.S: ImageVector
    get() {
        if (_S != null) {
            return _S!!
        }
        _S = ImageVector.Builder(
            name = "S",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 157.5f)
                curveTo(0f, 88.2f, 56.2f, 32f, 125.5f, 32f)
                lineTo(272f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(125.5f, 96f)
                curveToRelative(-34f, 0f, -61.5f, 27.5f, -61.5f, 61.5f)
                curveToRelative(0f, 31f, 23.1f, 57.2f, 53.9f, 61f)
                lineTo(210.1f, 230f)
                curveTo(272.9f, 237.9f, 320f, 291.2f, 320f, 354.5f)
                curveTo(320f, 423.8f, 263.8f, 480f, 194.5f, 480f)
                lineTo(48f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(146.5f, 0f)
                curveToRelative(34f, 0f, 61.5f, -27.5f, 61.5f, -61.5f)
                curveToRelative(0f, -31f, -23.1f, -57.2f, -53.9f, -61f)
                lineTo(109.9f, 282f)
                curveTo(47.1f, 274.1f, 0f, 220.8f, 0f, 157.5f)
                close()
            }
        }.build()
        return _S!!
    }

@Suppress("ObjectPropertyName")
private var _S: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Mitten: ImageVector
    get() {
        if (_Mitten != null) {
            return _Mitten!!
        }
        _Mitten = ImageVector.Builder(
            name = "Mitten",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 384f)
                lineTo(64f, 384f)
                lineTo(5.4f, 178.9f)
                curveTo(1.8f, 166.4f, 0f, 153.4f, 0f, 140.3f)
                curveTo(0f, 62.8f, 62.8f, 0f, 140.3f, 0f)
                lineToRelative(3.4f, 0f)
                curveToRelative(66f, 0f, 123.5f, 44.9f, 139.5f, 108.9f)
                lineToRelative(31.4f, 125.8f)
                lineToRelative(17.6f, -20.1f)
                curveTo(344.8f, 200.2f, 362.9f, 192f, 382f, 192f)
                lineToRelative(2.8f, 0f)
                curveToRelative(34.9f, 0f, 63.3f, 28.3f, 63.3f, 63.3f)
                curveToRelative(0f, 15.9f, -6f, 31.2f, -16.8f, 42.9f)
                lineTo(352f, 384f)
                close()
                moveTo(32f, 464f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(64f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -16f)
                close()
            }
        }.build()
        return _Mitten!!
    }

@Suppress("ObjectPropertyName")
private var _Mitten: ImageVector? = null

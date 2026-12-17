package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Dot: ImageVector
    get() {
        if (_Dot != null) {
            return _Dot!!
        }
        _Dot = ImageVector.Builder(
            name = "Dot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 128f)
                arcToRelative(48f, 48f, 0f, true, true, -48f, -48f)
                arcTo(48f, 48f, 0f, false, true, 176f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 128f)
                close()
            }
        }.build()
        return _Dot!!
    }

@Suppress("ObjectPropertyName")
private var _Dot: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Notches: ImageVector
    get() {
        if (_Notches != null) {
            return _Notches!!
        }
        _Notches = ImageVector.Builder(
            name = "Notches",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 40f)
                verticalLineTo(192f)
                horizontalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(195.06f, 32.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineToRelative(-152f, 152f)
                arcTo(8f, 8f, 0f, false, false, 40f, 200f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 195.06f, 32.61f)
                close()
                moveTo(184f, 184f)
                horizontalLineTo(59.31f)
                lineTo(184f, 59.31f)
                close()
            }
        }.build()
        return _Notches!!
    }

@Suppress("ObjectPropertyName")
private var _Notches: ImageVector? = null

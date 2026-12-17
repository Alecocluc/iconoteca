package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Martini: ImageVector
    get() {
        if (_Martini != null) {
            return _Martini!!
        }
        _Martini = ImageVector.Builder(
            name = "Martini",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.83f, 42.83f)
                arcTo(4f, 4f, 0f, false, false, 232f, 36f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, 6.83f)
                lineTo(124f, 145.66f)
                verticalLineTo(212f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(145.66f)
                close()
                moveTo(33.66f, 44f)
                horizontalLineTo(222.34f)
                lineToRelative(-24f, 24f)
                horizontalLineTo(57.66f)
                close()
                moveTo(128f, 138.34f)
                lineTo(65.66f, 76f)
                horizontalLineTo(190.34f)
                close()
            }
        }.build()
        return _Martini!!
    }

@Suppress("ObjectPropertyName")
private var _Martini: ImageVector? = null

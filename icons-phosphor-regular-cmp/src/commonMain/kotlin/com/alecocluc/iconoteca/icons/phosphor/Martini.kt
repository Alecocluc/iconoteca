package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Martini: ImageVector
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
                moveTo(237.66f, 45.66f)
                arcTo(8f, 8f, 0f, false, false, 232f, 32f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(120f, 147.31f)
                verticalLineTo(208f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(147.31f)
                close()
                moveTo(43.31f, 48f)
                horizontalLineTo(212.69f)
                lineToRelative(-16f, 16f)
                horizontalLineTo(59.31f)
                close()
                moveTo(128f, 132.69f)
                lineTo(75.31f, 80f)
                horizontalLineTo(180.69f)
                close()
            }
        }.build()
        return _Martini!!
    }

@Suppress("ObjectPropertyName")
private var _Martini: ImageVector? = null

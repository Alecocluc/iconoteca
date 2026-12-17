package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextAUnderline: ImageVector
    get() {
        if (_TextAUnderline != null) {
            return _TextAUnderline!!
        }
        _TextAUnderline = ImageVector.Builder(
            name = "TextAUnderline",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(62.3f, 171.62f)
                arcToRelative(4f, 4f, 0f, false, false, 5.32f, -1.92f)
                lineTo(85.36f, 132f)
                horizontalLineToRelative(85.28f)
                lineToRelative(17.74f, 37.7f)
                arcToRelative(4f, 4f, 0f, true, false, 7.24f, -3.4f)
                lineToRelative(-64f, -136f)
                arcToRelative(4f, 4f, 0f, false, false, -7.24f, 0f)
                lineToRelative(-64f, 136f)
                arcTo(4f, 4f, 0f, false, false, 62.3f, 171.62f)
                close()
                moveTo(128f, 41.39f)
                lineTo(166.87f, 124f)
                horizontalLineTo(89.13f)
                close()
                moveTo(220f, 216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 216f)
                close()
            }
        }.build()
        return _TextAUnderline!!
    }

@Suppress("ObjectPropertyName")
private var _TextAUnderline: ImageVector? = null

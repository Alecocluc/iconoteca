package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextB: ImageVector
    get() {
        if (_TextB != null) {
            return _TextB!!
        }
        _TextB = ImageVector.Builder(
            name = "TextB",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166.69f, 116.41f)
                arcTo(42f, 42f, 0f, false, false, 140f, 42f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(80f)
                arcToRelative(46f, 46f, 0f, false, false, 14.69f, -89.59f)
                close()
                moveTo(78f, 54f)
                horizontalLineToRelative(62f)
                arcToRelative(30f, 30f, 0f, false, true, 0f, 60f)
                horizontalLineTo(78f)
                close()
                moveToRelative(74f, 140f)
                horizontalLineTo(78f)
                verticalLineTo(126f)
                horizontalLineToRelative(74f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, 68f)
                close()
            }
        }.build()
        return _TextB!!
    }

@Suppress("ObjectPropertyName")
private var _TextB: ImageVector? = null

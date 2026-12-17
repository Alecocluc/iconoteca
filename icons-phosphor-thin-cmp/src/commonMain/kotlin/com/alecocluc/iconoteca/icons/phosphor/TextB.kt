package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextB: ImageVector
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
                moveTo(162.27f, 117.21f)
                arcTo(40f, 40f, 0f, false, false, 140f, 44f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(44f, 44f, 0f, false, false, 10.27f, -86.79f)
                close()
                moveTo(76f, 52f)
                horizontalLineToRelative(64f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                horizontalLineTo(76f)
                close()
                moveToRelative(76f, 144f)
                horizontalLineTo(76f)
                verticalLineTo(124f)
                horizontalLineToRelative(76f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                close()
            }
        }.build()
        return _TextB!!
    }

@Suppress("ObjectPropertyName")
private var _TextB: ImageVector? = null

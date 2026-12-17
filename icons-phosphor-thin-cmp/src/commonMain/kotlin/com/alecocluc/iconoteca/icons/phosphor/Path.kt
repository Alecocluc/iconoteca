package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Path: ImageVector
    get() {
        if (_Path != null) {
            return _Path!!
        }
        _Path = ImageVector.Builder(
            name = "Path",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 172f)
                arcToRelative(28f, 28f, 0f, false, false, -27.71f, 24f)
                horizontalLineTo(72f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                horizontalLineToRelative(96f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                horizontalLineTo(72f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, 88f)
                horizontalLineTo(172.29f)
                arcTo(28f, 28f, 0f, true, false, 200f, 172f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 200f, 220f)
                close()
            }
        }.build()
        return _Path!!
    }

@Suppress("ObjectPropertyName")
private var _Path: ImageVector? = null

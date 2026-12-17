package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Path: ImageVector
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
                moveTo(200f, 164f)
                arcToRelative(36.07f, 36.07f, 0f, false, false, -33.94f, 24f)
                horizontalLineTo(72f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, -56f)
                horizontalLineToRelative(96f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                horizontalLineTo(72f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 104f)
                horizontalLineToRelative(94.06f)
                arcTo(36f, 36f, 0f, true, false, 200f, 164f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 212f)
                close()
            }
        }.build()
        return _Path!!
    }

@Suppress("ObjectPropertyName")
private var _Path: ImageVector? = null

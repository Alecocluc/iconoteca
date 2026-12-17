package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Crosshair: ImageVector
    get() {
        if (_Crosshair != null) {
            return _Crosshair!!
        }
        _Crosshair = ImageVector.Builder(
            name = "Crosshair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 124f)
                horizontalLineTo(219.91f)
                arcTo(92.13f, 92.13f, 0f, false, false, 132f, 36.09f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(36.09f)
                arcTo(92.13f, 92.13f, 0f, false, false, 36.09f, 124f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(36.09f)
                arcTo(92.13f, 92.13f, 0f, false, false, 124f, 219.91f)
                verticalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(219.91f)
                arcTo(92.13f, 92.13f, 0f, false, false, 219.91f, 132f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(132f, 211.9f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(11.9f)
                arcTo(84.11f, 84.11f, 0f, false, true, 44.1f, 132f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(44.1f)
                arcTo(84.11f, 84.11f, 0f, false, true, 124f, 44.1f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(44.1f)
                arcTo(84.11f, 84.11f, 0f, false, true, 211.9f, 124f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(11.9f)
                arcTo(84.11f, 84.11f, 0f, false, true, 132f, 211.9f)
                close()
                moveTo(128f, 92f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 92f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _Crosshair!!
    }

@Suppress("ObjectPropertyName")
private var _Crosshair: ImageVector? = null

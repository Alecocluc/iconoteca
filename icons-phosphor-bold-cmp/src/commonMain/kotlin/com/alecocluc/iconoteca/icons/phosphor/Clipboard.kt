package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Clipboard: ImageVector
    get() {
        if (_Clipboard != null) {
            return _Clipboard!!
        }
        _Clipboard = ImageVector.Builder(
            name = "Clipboard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 28f)
                horizontalLineTo(165.47f)
                arcToRelative(51.88f, 51.88f, 0f, false, false, -74.94f, 0f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 48f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 200f, 28f)
                close()
                moveTo(155.71f, 60f)
                horizontalLineTo(100.29f)
                arcToRelative(28f, 28f, 0f, false, true, 55.42f, 0f)
                close()
                moveTo(196f, 212f)
                horizontalLineTo(60f)
                verticalLineTo(52f)
                horizontalLineTo(77.41f)
                arcTo(52.13f, 52.13f, 0f, false, false, 76f, 64f)
                verticalLineToRelative(8f)
                arcTo(12f, 12f, 0f, false, false, 88f, 84f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcToRelative(52.13f, 52.13f, 0f, false, false, -1.41f, -12f)
                horizontalLineTo(196f)
                close()
            }
        }.build()
        return _Clipboard!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard: ImageVector? = null

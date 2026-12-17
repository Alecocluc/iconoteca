package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Clipboard: ImageVector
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
                moveTo(200f, 36f)
                horizontalLineTo(161.92f)
                arcToRelative(44f, 44f, 0f, false, false, -67.84f, 0f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 48f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 200f, 36f)
                close()
                moveToRelative(-72f, -8f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                verticalLineTo(64f)
                arcTo(36f, 36f, 0f, false, true, 128f, 28f)
                close()
                moveToRelative(76f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(88.83f)
                arcTo(43.71f, 43.71f, 0f, false, false, 84f, 64f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(64f)
                arcToRelative(43.71f, 43.71f, 0f, false, false, -4.83f, -20f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Clipboard!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard: ImageVector? = null

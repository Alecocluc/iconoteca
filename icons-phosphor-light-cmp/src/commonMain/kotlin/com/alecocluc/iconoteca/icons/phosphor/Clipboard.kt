package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Clipboard: ImageVector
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
                moveTo(200f, 34f)
                horizontalLineTo(162.83f)
                arcToRelative(45.91f, 45.91f, 0f, false, false, -69.66f, 0f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 48f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 200f, 34f)
                close()
                moveToRelative(-72f, -4f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, 34f)
                verticalLineToRelative(2f)
                horizontalLineTo(94f)
                verticalLineTo(64f)
                arcTo(34f, 34f, 0f, false, true, 128f, 30f)
                close()
                moveToRelative(74f, 186f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(85.67f)
                arcTo(45.77f, 45.77f, 0f, false, false, 82f, 64f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(64f)
                arcToRelative(45.77f, 45.77f, 0f, false, false, -3.67f, -18f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Clipboard!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard: ImageVector? = null

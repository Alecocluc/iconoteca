package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Clipboard: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 48f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(96f)
                arcToRelative(39.83f, 39.83f, 0f, false, false, -8f, 24f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(80f)
                verticalLineTo(64f)
                arcToRelative(39.83f, 39.83f, 0f, false, false, -8f, -24f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 208f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 32f)
                horizontalLineTo(163.74f)
                arcToRelative(47.92f, 47.92f, 0f, false, false, -71.48f, 0f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 48f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 200f, 32f)
                close()
                moveToRelative(-72f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                horizontalLineTo(96f)
                arcTo(32f, 32f, 0f, false, true, 128f, 32f)
                close()
                moveToRelative(72f, 184f)
                horizontalLineTo(56f)
                verticalLineTo(48f)
                horizontalLineTo(82.75f)
                arcTo(47.93f, 47.93f, 0f, false, false, 80f, 64f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcToRelative(47.93f, 47.93f, 0f, false, false, -2.75f, -16f)
                horizontalLineTo(200f)
                close()
            }
        }.build()
        return _Clipboard!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard: ImageVector? = null

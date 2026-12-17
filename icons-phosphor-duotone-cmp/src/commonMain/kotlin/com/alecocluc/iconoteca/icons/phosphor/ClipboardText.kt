package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ClipboardText: ImageVector
    get() {
        if (_ClipboardText != null) {
            return _ClipboardText!!
        }
        _ClipboardText = ImageVector.Builder(
            name = "ClipboardText",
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
                moveTo(168f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 152f)
                close()
                moveToRelative(-8f, -40f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(56f, -64f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 56f, 32f)
                horizontalLineTo(92.26f)
                arcToRelative(47.92f, 47.92f, 0f, false, true, 71.48f, 0f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 48f)
                close()
                moveTo(96f, 64f)
                horizontalLineToRelative(64f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                close()
                moveTo(200f, 48f)
                horizontalLineTo(173.25f)
                arcTo(47.93f, 47.93f, 0f, false, true, 176f, 64f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(47.93f, 47.93f, 0f, false, true, 2.75f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(216f)
                horizontalLineTo(200f)
                close()
            }
        }.build()
        return _ClipboardText!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardText: ImageVector? = null

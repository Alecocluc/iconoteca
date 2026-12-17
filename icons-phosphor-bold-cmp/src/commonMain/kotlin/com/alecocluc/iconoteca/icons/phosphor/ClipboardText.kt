package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ClipboardText: ImageVector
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
            ) {
                moveTo(172f, 156f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 172f, 156f)
                close()
                moveToRelative(-12f, -52f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(60f, -56f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 56f, 28f)
                horizontalLineTo(90.53f)
                arcToRelative(51.88f, 51.88f, 0f, false, true, 74.94f, 0f)
                horizontalLineTo(200f)
                arcTo(20f, 20f, 0f, false, true, 220f, 48f)
                close()
                moveTo(128f, 36f)
                arcToRelative(28f, 28f, 0f, false, false, -27.71f, 24f)
                horizontalLineToRelative(55.42f)
                arcTo(28f, 28f, 0f, false, false, 128f, 36f)
                close()
                moveToRelative(68f, 16f)
                horizontalLineTo(178.59f)
                arcTo(52.13f, 52.13f, 0f, false, true, 180f, 64f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 76f, 72f)
                verticalLineTo(64f)
                arcToRelative(52.13f, 52.13f, 0f, false, true, 1.41f, -12f)
                horizontalLineTo(60f)
                verticalLineTo(212f)
                horizontalLineTo(196f)
                close()
            }
        }.build()
        return _ClipboardText!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardText: ImageVector? = null

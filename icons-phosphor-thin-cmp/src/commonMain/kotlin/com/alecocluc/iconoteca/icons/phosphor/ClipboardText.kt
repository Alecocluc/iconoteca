package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ClipboardText: ImageVector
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
                moveTo(164f, 152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 152f)
                close()
                moveToRelative(-4f, -36f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(52f, -68f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 56f, 36f)
                horizontalLineTo(94.08f)
                arcToRelative(44f, 44f, 0f, false, true, 67.84f, 0f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, true, 212f, 48f)
                close()
                moveTo(92f, 64f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(72f)
                verticalLineTo(64f)
                arcToRelative(36f, 36f, 0f, false, false, -72f, 0f)
                close()
                moveTo(204f, 48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(167.17f)
                arcTo(43.71f, 43.71f, 0f, false, true, 172f, 64f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(43.71f, 43.71f, 0f, false, true, 4.83f, -20f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _ClipboardText!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardText: ImageVector? = null

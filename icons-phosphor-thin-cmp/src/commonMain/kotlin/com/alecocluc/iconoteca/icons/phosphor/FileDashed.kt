package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileDashed: ImageVector
    get() {
        if (_FileDashed != null) {
            return _FileDashed!!
        }
        _FileDashed = ImageVector.Builder(
            name = "FileDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76f, 224f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 76f, 224f)
                close()
                moveTo(212f, 88f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(36f)
                horizontalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineToRelative(56f, 56f)
                arcTo(4f, 4f, 0f, false, true, 212f, 88f)
                close()
                moveToRelative(-56f, -4f)
                horizontalLineToRelative(42.34f)
                lineTo(156f, 41.66f)
                close()
                moveTo(80f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(208f, 172f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(176f)
                arcTo(4f, 4f, 0f, false, false, 208f, 172f)
                close()
                moveTo(48f, 148f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, false, 48f, 148f)
                close()
                moveToRelative(104f, 72f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _FileDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FileDashed: ImageVector? = null

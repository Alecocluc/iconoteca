package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LockKey: ImageVector
    get() {
        if (_LockKey != null) {
            return _LockKey!!
        }
        _LockKey = ImageVector.Builder(
            name = "LockKey",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 84f)
                horizontalLineTo(172f)
                verticalLineTo(56f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 96f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 208f, 84f)
                close()
                moveTo(92f, 56f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(92f)
                close()
                moveTo(212f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-84f, -92f)
                arcToRelative(24f, 24f, 0f, false, false, -4f, 47.66f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(163.66f)
                arcTo(24f, 24f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _LockKey!!
    }

@Suppress("ObjectPropertyName")
private var _LockKey: ImageVector? = null

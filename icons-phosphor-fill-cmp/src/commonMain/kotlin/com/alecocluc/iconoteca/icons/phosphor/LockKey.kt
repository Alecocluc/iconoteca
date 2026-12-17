package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LockKey: ImageVector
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
                moveTo(208f, 80f)
                horizontalLineTo(176f)
                verticalLineTo(56f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                verticalLineTo(80f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 96f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 208f, 80f)
                close()
                moveToRelative(-72f, 78.63f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(158.63f)
                arcToRelative(24f, 24f, 0f, true, true, 16f, 0f)
                close()
                moveTo(160f, 80f)
                horizontalLineTo(96f)
                verticalLineTo(56f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                close()
            }
        }.build()
        return _LockKey!!
    }

@Suppress("ObjectPropertyName")
private var _LockKey: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LockKey: ImageVector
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
                moveTo(208f, 76f)
                horizontalLineTo(180f)
                verticalLineTo(56f)
                arcTo(52f, 52f, 0f, false, false, 76f, 56f)
                verticalLineTo(76f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 96f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 208f, 76f)
                close()
                moveTo(100f, 56f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(100f)
                close()
                moveTo(204f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(100f)
                horizontalLineTo(204f)
                close()
                moveToRelative(-76f, -92f)
                arcToRelative(32f, 32f, 0f, false, false, -12f, 61.66f)
                verticalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-6.34f)
                arcTo(32f, 32f, 0f, false, false, 128f, 112f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 128f, 136f)
                close()
            }
        }.build()
        return _LockKey!!
    }

@Suppress("ObjectPropertyName")
private var _LockKey: ImageVector? = null

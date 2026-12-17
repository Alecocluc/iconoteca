package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LockLaminated: ImageVector
    get() {
        if (_LockLaminated != null) {
            return _LockLaminated!!
        }
        _LockLaminated = ImageVector.Builder(
            name = "LockLaminated",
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
                moveTo(52f, 144f)
                horizontalLineTo(204f)
                verticalLineToRelative(16f)
                horizontalLineTo(52f)
                close()
                moveToRelative(48f, -88f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(100f)
                close()
                moveToRelative(104f, 44f)
                verticalLineToRelative(20f)
                horizontalLineTo(52f)
                verticalLineTo(100f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(184f)
                horizontalLineTo(204f)
                verticalLineToRelative(20f)
                close()
            }
        }.build()
        return _LockLaminated!!
    }

@Suppress("ObjectPropertyName")
private var _LockLaminated: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LockLaminated: ImageVector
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
                moveTo(44f, 124f)
                horizontalLineTo(212f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(212f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveTo(92f, 56f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(92f)
                close()
                moveTo(48f, 92f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(44f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, true, 48f, 92f)
                close()
                moveTo(208f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineTo(212f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 208f, 212f)
                close()
            }
        }.build()
        return _LockLaminated!!
    }

@Suppress("ObjectPropertyName")
private var _LockLaminated: ImageVector? = null

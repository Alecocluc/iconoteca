package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LockLaminated: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 96f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 96f)
                close()
            }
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
                moveTo(48f, 128f)
                horizontalLineTo(208f)
                verticalLineToRelative(16f)
                horizontalLineTo(48f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(208f)
                verticalLineToRelative(16f)
                horizontalLineTo(48f)
                close()
                moveTo(96f, 56f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineTo(80f)
                horizontalLineTo(96f)
                close()
                moveTo(208f, 96f)
                verticalLineToRelative(16f)
                horizontalLineTo(48f)
                verticalLineTo(96f)
                close()
                moveToRelative(0f, 112f)
                horizontalLineTo(48f)
                verticalLineTo(192f)
                horizontalLineTo(208f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _LockLaminated!!
    }

@Suppress("ObjectPropertyName")
private var _LockLaminated: ImageVector? = null

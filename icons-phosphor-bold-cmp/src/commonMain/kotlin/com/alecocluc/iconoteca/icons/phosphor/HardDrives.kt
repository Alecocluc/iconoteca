package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HardDrives: ImageVector
    get() {
        if (_HardDrives != null) {
            return _HardDrives!!
        }
        _HardDrives = ImageVector.Builder(
            name = "HardDrives",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineToRelative(56f)
                horizontalLineTo(52f)
                verticalLineTo(60f)
                close()
                moveTo(52f, 196f)
                verticalLineTo(140f)
                horizontalLineTo(204f)
                verticalLineToRelative(56f)
                close()
                moveTo(160f, 88f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 160f, 88f)
                close()
                moveToRelative(32f, 80f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 168f)
                close()
            }
        }.build()
        return _HardDrives!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrives: ImageVector? = null

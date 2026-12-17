package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DiceFour: ImageVector
    get() {
        if (_DiceFour != null) {
            return _DiceFour!!
        }
        _DiceFour = ImageVector.Builder(
            name = "DiceFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 28f)
                horizontalLineTo(64f)
                arcTo(36f, 36f, 0f, false, false, 28f, 64f)
                verticalLineTo(192f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineTo(192f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(64f)
                arcTo(36f, 36f, 0f, false, false, 192f, 28f)
                close()
                moveToRelative(12f, 164f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 64f, 52f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveTo(112f, 96f)
                arcTo(16f, 16f, 0f, true, true, 96f, 80f)
                arcTo(16f, 16f, 0f, false, true, 112f, 96f)
                close()
                moveToRelative(64f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 96f)
                close()
                moveToRelative(-64f, 64f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 160f)
                close()
                moveToRelative(64f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 160f)
                close()
            }
        }.build()
        return _DiceFour!!
    }

@Suppress("ObjectPropertyName")
private var _DiceFour: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DiceFour: ImageVector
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
                moveTo(192f, 36f)
                horizontalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 36f, 64f)
                verticalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 192f, 36f)
                close()
                moveToRelative(20f, 156f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 64f, 44f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
                moveTo(108f, 100f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 108f, 100f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 164f, 100f)
                close()
                moveToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 108f, 156f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 164f, 156f)
                close()
            }
        }.build()
        return _DiceFour!!
    }

@Suppress("ObjectPropertyName")
private var _DiceFour: ImageVector? = null

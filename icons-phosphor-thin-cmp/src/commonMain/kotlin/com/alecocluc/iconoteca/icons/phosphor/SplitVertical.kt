package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SplitVertical: ImageVector
    get() {
        if (_SplitVertical != null) {
            return _SplitVertical!!
        }
        _SplitVertical = ImageVector.Builder(
            name = "SplitVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineToRelative(66.34f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(124f, 222.34f)
                verticalLineTo(156f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(208f)
                arcTo(4f, 4f, 0f, false, true, 212f, 152f)
                close()
                moveTo(48f, 108f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(33.66f)
                lineToRelative(25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(124f, 33.66f)
                verticalLineTo(100f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
        }.build()
        return _SplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical: ImageVector? = null

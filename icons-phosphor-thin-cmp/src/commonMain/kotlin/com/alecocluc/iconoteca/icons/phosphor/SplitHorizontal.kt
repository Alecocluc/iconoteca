package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SplitHorizontal: ImageVector
    get() {
        if (_SplitHorizontal != null) {
            return _SplitHorizontal!!
        }
        _SplitHorizontal = ImageVector.Builder(
            name = "SplitHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 48f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(132f)
                horizontalLineTo(33.66f)
                lineToRelative(25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(33.66f, 124f)
                horizontalLineTo(100f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(126.83f, 77.17f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(222.34f, 124f)
                horizontalLineTo(156f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(132f)
                horizontalLineToRelative(66.34f)
                lineToRelative(-25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(4f, 4f, 0f, false, false, 234.83f, 125.17f)
                close()
            }
        }.build()
        return _SplitHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal: ImageVector? = null

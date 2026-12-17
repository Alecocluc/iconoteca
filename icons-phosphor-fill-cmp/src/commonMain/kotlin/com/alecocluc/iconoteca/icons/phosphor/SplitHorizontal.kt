package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SplitHorizontal: ImageVector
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
                moveTo(112f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(136f)
                horizontalLineTo(64f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 64f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(96f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(125.66f, 74.34f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 192f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(160f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(136f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 122.34f)
                close()
            }
        }.build()
        return _SplitHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal: ImageVector? = null

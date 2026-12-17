package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsSplit: ImageVector
    get() {
        if (_ArrowsSplit != null) {
            return _ArrowsSplit!!
        }
        _ArrowsSplit = ImageVector.Builder(
            name = "ArrowsSplit",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 189.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(184f, 196.69f)
                verticalLineTo(139.31f)
                lineToRelative(-56f, -56f)
                lineToRelative(-56f, 56f)
                verticalLineToRelative(57.38f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(56f, 196.69f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 2.34f, -5.66f)
                lineTo(120f, 68.69f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(68.69f)
                lineToRelative(61.66f, 61.65f)
                arcTo(8f, 8f, 0f, false, true, 200f, 136f)
                verticalLineToRelative(60.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
            }
        }.build()
        return _ArrowsSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsSplit: ImageVector? = null

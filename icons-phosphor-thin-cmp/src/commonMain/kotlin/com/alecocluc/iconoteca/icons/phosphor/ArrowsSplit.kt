package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsSplit: ImageVector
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
                moveTo(226.83f, 186.83f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(188f, 206.34f)
                verticalLineTo(137.66f)
                lineToRelative(-60f, -60f)
                lineToRelative(-60f, 60f)
                verticalLineToRelative(68.68f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(60f, 206.34f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, true, 1.17f, -2.83f)
                lineTo(124f, 70.34f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(70.34f)
                lineToRelative(62.83f, 62.83f)
                arcTo(4f, 4f, 0f, false, true, 196f, 136f)
                verticalLineToRelative(70.34f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _ArrowsSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsSplit: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsSplit: ImageVector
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
                moveTo(228.24f, 188.24f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(186f, 201.51f)
                verticalLineToRelative(-63f)
                lineToRelative(-58f, -58f)
                lineToRelative(-58f, 58f)
                verticalLineToRelative(63f)
                lineToRelative(21.76f, -21.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(58f, 201.51f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, true, 1.76f, -4.24f)
                lineTo(122f, 69.51f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(69.51f)
                lineToRelative(62.24f, 62.25f)
                arcTo(6f, 6f, 0f, false, true, 198f, 136f)
                verticalLineToRelative(65.51f)
                lineToRelative(21.76f, -21.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _ArrowsSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsSplit: ImageVector? = null

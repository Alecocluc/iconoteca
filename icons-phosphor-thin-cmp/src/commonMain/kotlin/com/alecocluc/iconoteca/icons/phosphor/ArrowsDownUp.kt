package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsDownUp: ImageVector
    get() {
        if (_ArrowsDownUp != null) {
            return _ArrowsDownUp!!
        }
        _ArrowsDownUp = ImageVector.Builder(
            name = "ArrowsDownUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(114.83f, 173.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(76f, 198.34f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(198.34f)
                lineToRelative(25.17f, -25.17f)
                arcTo(4f, 4f, 0f, false, true, 114.83f, 173.17f)
                close()
                moveToRelative(96f, -96f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(172f, 57.66f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(57.66f)
                lineToRelative(25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                close()
            }
        }.build()
        return _ArrowsDownUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsDownUp: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsMerge: ImageVector
    get() {
        if (_ArrowsMerge != null) {
            return _ArrowsMerge!!
        }
        _ArrowsMerge = ImageVector.Builder(
            name = "ArrowsMerge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 40f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -1.17f, 2.83f)
                lineTo(132f, 161.66f)
                verticalLineToRelative(60.68f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(124f, 222.34f)
                verticalLineTo(161.66f)
                lineTo(69.17f, 106.83f)
                arcTo(4f, 4f, 0f, false, true, 68f, 104f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(62.34f)
                lineToRelative(52f, 52f)
                lineToRelative(52f, -52f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ArrowsMerge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMerge: ImageVector? = null

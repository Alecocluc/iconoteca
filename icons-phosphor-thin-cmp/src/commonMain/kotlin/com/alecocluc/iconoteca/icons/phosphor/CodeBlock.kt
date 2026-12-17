package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CodeBlock: ImageVector
    get() {
        if (_CodeBlock != null) {
            return _CodeBlock!!
        }
        _CodeBlock = ImageVector.Builder(
            name = "CodeBlock",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(61.17f, 98.83f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(37.66f, 64f)
                lineTo(66.83f, 93.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(130.34f, 64f)
                lineTo(101.17f, 93.17f)
                arcTo(4f, 4f, 0f, false, false, 101.17f, 98.83f)
                close()
                moveTo(200f, 44f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 200f, 44f)
                close()
            }
        }.build()
        return _CodeBlock!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlock: ImageVector? = null

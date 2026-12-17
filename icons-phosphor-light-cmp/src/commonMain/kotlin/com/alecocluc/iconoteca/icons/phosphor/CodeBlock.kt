package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CodeBlock: ImageVector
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
                moveTo(59.76f, 100.24f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, 8.48f)
                lineTo(40.49f, 64f)
                lineTo(68.24f, 91.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.48f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                lineTo(127.51f, 64f)
                lineTo(99.76f, 91.76f)
                arcTo(6f, 6f, 0f, false, false, 99.76f, 100.24f)
                close()
                moveTo(200f, 42f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 200f, 42f)
                close()
            }
        }.build()
        return _CodeBlock!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlock: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CodeBlock: ImageVector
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
                moveTo(51.51f, 104.49f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                lineTo(45f, 64f)
                lineTo(68.49f, 87.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineTo(123f, 64f)
                lineTo(99.51f, 87.51f)
                arcTo(12f, 12f, 0f, false, false, 99.51f, 104.49f)
                close()
                moveTo(200f, 36f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(16f)
                verticalLineTo(196f)
                horizontalLineTo(60f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(60f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 200f, 36f)
                close()
            }
        }.build()
        return _CodeBlock!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlock: ImageVector? = null

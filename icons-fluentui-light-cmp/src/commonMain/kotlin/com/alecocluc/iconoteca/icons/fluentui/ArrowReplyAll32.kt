package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowReplyAll32: ImageVector
    get() {
        if (_ArrowReplyAll32 != null) {
            return _ArrowReplyAll32!!
        }
        _ArrowReplyAll32 = ImageVector.Builder(
            name = "ArrowReplyAll32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.85f, 6.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(4.21f, 13.5f)
                lineToRelative(6.64f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-7f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(7f, -7f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(10.71f, 13f)
                horizontalLineToRelative(5.79f)
                curveTo(23.4f, 13f, 29f, 18.6f, 29f, 25.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(11.5f, 11.5f, 0f, false, false, 16.5f, 14f)
                horizontalLineToRelative(-5.8f)
                lineToRelative(6.15f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-7f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(7f, -7f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll32: ImageVector? = null

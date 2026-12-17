package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSync16: ImageVector
    get() {
        if (_ArrowSync16 != null) {
            return _ArrowSync16!!
        }
        _ArrowSync16 = ImageVector.Builder(
            name = "ArrowSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.15f, 0.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(7.79f, 3f)
                arcToRelative(5f, 5f, 0f, false, false, -2.94f, 8.88f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.63f, 0.78f)
                arcTo(5.99f, 5.99f, 0f, false, true, 7.8f, 2f)
                lineToRelative(-0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(3.92f, 2.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.07f)
                arcTo(5.99f, 5.99f, 0f, false, true, 8.2f, 14f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                arcToRelative(5f, 5f, 0f, false, false, 2.94f, -8.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.08f, -0.7f)
                close()
            }
        }.build()
        return _ArrowSync16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSync16: ImageVector? = null

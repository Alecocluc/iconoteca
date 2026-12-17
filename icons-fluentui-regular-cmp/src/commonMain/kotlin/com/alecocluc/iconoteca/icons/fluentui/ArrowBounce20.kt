package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowBounce20: ImageVector
    get() {
        if (_ArrowBounce20 != null) {
            return _ArrowBounce20!!
        }
        _ArrowBounce20 = ImageVector.Builder(
            name = "ArrowBounce20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(7.7f)
                lineToRelative(7.15f, 7.15f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(7f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-6.65f, 6.64f)
                lineTo(3.7f, 7f)
                horizontalLineToRelative(5.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _ArrowBounce20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBounce20: ImageVector? = null

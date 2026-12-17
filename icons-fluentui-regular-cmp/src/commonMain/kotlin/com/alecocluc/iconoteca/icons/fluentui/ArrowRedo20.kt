package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRedo20: ImageVector
    get() {
        if (_ArrowRedo20 != null) {
            return _ArrowRedo20!!
        }
        _ArrowRedo20 = ImageVector.Builder(
            name = "ArrowRedo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4.9f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, 0.6f)
                horizontalLineToRelative(-4.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.6f)
                lineToRelative(-3.48f, -3.02f)
                arcToRelative(4f, 4f, 0f, true, false, -5.24f, 6.04f)
                lineToRelative(8.17f, 7.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.66f, 0.76f)
                lineToRelative(-8.17f, -7.1f)
                arcToRelative(5f, 5f, 0f, true, true, 6.56f, -7.55f)
                lineTo(15f, 6.46f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _ArrowRedo20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo20: ImageVector? = null

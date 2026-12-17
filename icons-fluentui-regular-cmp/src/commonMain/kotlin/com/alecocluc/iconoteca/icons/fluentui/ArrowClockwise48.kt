package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowClockwise48: ImageVector
    get() {
        if (_ArrowClockwise48 != null) {
            return _ArrowClockwise48!!
        }
        _ArrowClockwise48 = ImageVector.Builder(
            name = "ArrowClockwise48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 24f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, 26.9f, -10.5f)
                horizontalLineToRelative(-4.15f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(2.8f)
                arcToRelative(18f, 18f, 0f, true, false, 5.26f, 10f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.47f, 0.4f)
                arcTo(15.5f, 15.5f, 0f, true, true, 8.5f, 24f)
                close()
            }
        }.build()
        return _ArrowClockwise48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise48: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwise48: ImageVector
    get() {
        if (_ArrowCounterclockwise48 != null) {
            return _ArrowCounterclockwise48!!
        }
        _ArrowCounterclockwise48 = ImageVector.Builder(
            name = "ArrowCounterclockwise48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.5f, 24f)
                arcToRelative(15.5f, 15.5f, 0f, false, false, -26.9f, -10.5f)
                horizontalLineToRelative(4.15f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-6.5f)
                curveTo(9.56f, 16f, 9f, 15.44f, 9f, 14.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(2.8f)
                arcToRelative(18f, 18f, 0f, true, true, -5.26f, 10f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.47f, 0.4f)
                arcTo(15.5f, 15.5f, 0f, true, false, 39.5f, 24f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise48: ImageVector? = null

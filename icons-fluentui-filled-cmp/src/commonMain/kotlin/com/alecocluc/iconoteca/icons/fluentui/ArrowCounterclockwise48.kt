package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwise48: ImageVector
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
                moveTo(39f, 24f)
                arcToRelative(15f, 15f, 0f, false, false, -25.2f, -11f)
                horizontalLineToRelative(3.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 14.5f)
                verticalLineToRelative(-7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(3.08f)
                arcToRelative(18f, 18f, 0f, true, true, -5.8f, 10.7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.97f, 0.45f)
                arcTo(15f, 15f, 0f, true, false, 39f, 24f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise48: ImageVector? = null

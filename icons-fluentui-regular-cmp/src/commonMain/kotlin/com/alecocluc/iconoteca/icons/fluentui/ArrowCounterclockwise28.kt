package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwise28: ImageVector
    get() {
        if (_ArrowCounterclockwise28 != null) {
            return _ArrowCounterclockwise28!!
        }
        _ArrowCounterclockwise28 = ImageVector.Builder(
            name = "ArrowCounterclockwise28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 14f)
                arcTo(9.5f, 9.5f, 0f, false, false, 7.07f, 7.5f)
                horizontalLineToRelative(2.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 8.25f)
                verticalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.7f)
                arcToRelative(11f, 11f, 0f, true, true, -3.42f, 6.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.49f, 0.2f)
                arcTo(9.5f, 9.5f, 0f, true, false, 23.5f, 14f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise28: ImageVector? = null

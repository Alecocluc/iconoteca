package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowClockwise28: ImageVector
    get() {
        if (_ArrowClockwise28 != null) {
            return _ArrowClockwise28!!
        }
        _ArrowClockwise28 = ImageVector.Builder(
            name = "ArrowClockwise28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 14f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 16.43f, -6.5f)
                horizontalLineToRelative(-2.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.7f)
                arcToRelative(11f, 11f, 0f, true, false, 3.42f, 6.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.49f, 0.2f)
                arcTo(9.5f, 9.5f, 0f, true, true, 4.5f, 14f)
                close()
            }
        }.build()
        return _ArrowClockwise28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise28: ImageVector? = null

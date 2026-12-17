package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowClockwise12: ImageVector
    get() {
        if (_ArrowClockwise12 != null) {
            return _ArrowClockwise12!!
        }
        _ArrowClockwise12 = ImageVector.Builder(
            name = "ArrowClockwise12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9f, 2f)
                verticalLineToRelative(0.65f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 1.42f, 4.2f)
                curveToRelative(0.09f, -0.46f, -0.3f, -0.85f, -0.78f, -0.85f)
                curveToRelative(-0.35f, 0f, -0.63f, 0.3f, -0.7f, 0.64f)
                arcTo(3f, 3f, 0f, true, true, 7.66f, 3.5f)
                horizontalLineToRelative(-0.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineTo(2f)
                close()
            }
        }.build()
        return _ArrowClockwise12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise12: ImageVector? = null

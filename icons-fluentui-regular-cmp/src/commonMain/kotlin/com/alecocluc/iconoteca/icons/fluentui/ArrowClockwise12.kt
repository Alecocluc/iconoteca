package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowClockwise12: ImageVector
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
                moveTo(8.97f, 6.45f)
                curveTo(9f, 6.2f, 9.2f, 6f, 9.45f, 6f)
                curveToRelative(0.3f, 0f, 0.55f, 0.25f, 0.51f, 0.54f)
                arcTo(4f, 4f, 0f, true, true, 9f, 3.35f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.74f)
                arcTo(3f, 3f, 0f, false, false, 3f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 5.97f, 0.45f)
                close()
            }
        }.build()
        return _ArrowClockwise12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise12: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwise12: ImageVector
    get() {
        if (_ArrowCounterclockwise12 != null) {
            return _ArrowCounterclockwise12!!
        }
        _ArrowCounterclockwise12 = ImageVector.Builder(
            name = "ArrowCounterclockwise12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.85f)
                arcTo(3.99f, 3.99f, 0f, false, true, 10f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, -7.96f, 0.54f)
                curveToRelative(-0.04f, -0.3f, 0.2f, -0.54f, 0.5f, -0.54f)
                curveToRelative(0.26f, 0f, 0.46f, 0.2f, 0.5f, 0.45f)
                arcTo(3f, 3f, 0f, true, false, 3.75f, 4f)
                horizontalLineToRelative(0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise12: ImageVector? = null

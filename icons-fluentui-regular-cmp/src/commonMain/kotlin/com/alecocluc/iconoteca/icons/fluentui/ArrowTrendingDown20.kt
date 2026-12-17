package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrendingDown20: ImageVector
    get() {
        if (_ArrowTrendingDown20 != null) {
            return _ArrowTrendingDown20!!
        }
        _ArrowTrendingDown20 = ImageVector.Builder(
            name = "ArrowTrendingDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.96f, 14.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.3f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-5.8f, -5.8f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-5.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(8f, 9.29f)
                lineToRelative(2.15f, -2.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(17f, 13.29f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0.2f)
                close()
            }
        }.build()
        return _ArrowTrendingDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingDown20: ImageVector? = null

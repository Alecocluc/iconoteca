package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrendingWrench20: ImageVector
    get() {
        if (_ArrowTrendingWrench20 != null) {
            return _ArrowTrendingWrench20!!
        }
        _ArrowTrendingWrench20 = ImageVector.Builder(
            name = "ArrowTrendingWrench20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(-4.65f, 4.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(9f, 7.71f)
                lineToRelative(-5.15f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                lineTo(11f, 8.29f)
                lineTo(15.3f, 4f)
                horizontalLineToRelative(-2.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-0.4f, 6.71f)
                curveToRelative(0.26f, -0.26f, 0.16f, -0.7f, -0.2f, -0.74f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.71f, 4.66f)
                lineToRelative(-2.72f, 2.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.13f, 2.13f)
                lineToRelative(2.7f, -2.71f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.66f, -3.7f)
                curveToRelative(-0.04f, -0.37f, -0.48f, -0.48f, -0.74f, -0.22f)
                lineToRelative(-0.97f, 0.97f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.12f, -2.12f)
                lineToRelative(0.97f, -0.97f)
                close()
            }
        }.build()
        return _ArrowTrendingWrench20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingWrench20: ImageVector? = null

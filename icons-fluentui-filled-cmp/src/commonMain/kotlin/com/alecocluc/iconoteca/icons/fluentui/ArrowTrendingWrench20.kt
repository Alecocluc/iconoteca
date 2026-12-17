package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrendingWrench20: ImageVector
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
                moveTo(16.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.26f, -0.14f, 0.5f, -0.34f, 0.63f)
                arcToRelative(1.38f, 1.38f, 0f, false, false, -1.15f, -0.9f)
                horizontalLineTo(16f)
                verticalLineTo(5.56f)
                lineToRelative(-4.22f, 4.22f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineTo(9f, 8.06f)
                lineToRelative(-4.72f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(1.72f, 1.72f)
                lineToRelative(3.69f, -3.69f)
                horizontalLineToRelative(-2.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(-0.65f, 6.71f)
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

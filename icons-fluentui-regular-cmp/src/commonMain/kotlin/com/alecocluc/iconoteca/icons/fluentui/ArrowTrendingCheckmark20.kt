package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrendingCheckmark20: ImageVector
    get() {
        if (_ArrowTrendingCheckmark20 != null) {
            return _ArrowTrendingCheckmark20!!
        }
        _ArrowTrendingCheckmark20 = ImageVector.Builder(
            name = "ArrowTrendingCheckmark20",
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
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-1.62f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.05f)
                lineToRelative(-3.15f, 2.7f)
                lineToRelative(-1.18f, -1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.18f, 0.19f, 0.48f, 0.2f, 0.68f, 0.03f)
                lineToRelative(3.5f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, -0.7f)
                close()
            }
        }.build()
        return _ArrowTrendingCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingCheckmark20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrendingDown16: ImageVector
    get() {
        if (_ArrowTrendingDown16 != null) {
            return _ArrowTrendingDown16!!
        }
        _ArrowTrendingDown16 = ImageVector.Builder(
            name = "ArrowTrendingDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 12f)
                horizontalLineToRelative(5.04f)
                lineToRelative(0.09f, -0.02f)
                lineToRelative(0.06f, -0.02f)
                lineToRelative(0.06f, -0.03f)
                lineToRelative(0.06f, -0.04f)
                lineToRelative(0.06f, -0.05f)
                lineToRelative(0.04f, -0.05f)
                lineToRelative(0.04f, -0.06f)
                lineToRelative(0.03f, -0.08f)
                lineToRelative(0.01f, -0.04f)
                lineToRelative(0.01f, -0.09f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.99f, -0.09f)
                verticalLineTo(10.3f)
                lineTo(7.85f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.06f)
                lineToRelative(-0.07f, 0.06f)
                lineTo(5.5f, 6.79f)
                lineTo(2.85f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, 0.63f)
                lineToRelative(0.06f, 0.07f)
                lineToRelative(3f, 3f)
                curveToRelative(0.17f, 0.18f, 0.44f, 0.2f, 0.63f, 0.06f)
                lineToRelative(0.07f, -0.06f)
                lineTo(7.5f, 6.21f)
                lineTo(12.3f, 11f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineToRelative(0.09f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _ArrowTrendingDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingDown16: ImageVector? = null

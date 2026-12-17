package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrendingDown24: ImageVector
    get() {
        if (_ArrowTrendingDown24 != null) {
            return _ArrowTrendingDown24!!
        }
        _ArrowTrendingDown24 = ImageVector.Builder(
            name = "ArrowTrendingDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 19f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.88f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, -0.12f)
                verticalLineToRelative(4.7f)
                lineTo(12.7f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.31f, -0.08f)
                lineToRelative(-0.1f, 0.08f)
                lineTo(9f, 10.6f)
                lineToRelative(-5.28f, -5.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.5f, 1.32f)
                lineToRelative(0.08f, 0.1f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, 0.08f)
                lineToRelative(0.1f, -0.09f)
                lineTo(12f, 10.41f)
                lineTo(18.58f, 17f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, -0.99f, 0.88f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, 1f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _ArrowTrendingDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingDown24: ImageVector? = null

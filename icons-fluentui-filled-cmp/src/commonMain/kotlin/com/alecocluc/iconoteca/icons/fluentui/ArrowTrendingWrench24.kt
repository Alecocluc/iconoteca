package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrendingWrench24: ImageVector
    get() {
        if (_ArrowTrendingWrench24 != null) {
            return _ArrowTrendingWrench24!!
        }
        _ArrowTrendingWrench24 = ImageVector.Builder(
            name = "ArrowTrendingWrench24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2.59f)
                lineToRelative(-5.09f, 5.09f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.42f)
                lineToRelative(5.3f, -5.3f)
                lineToRelative(1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineTo(19f, 6.4f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                close()
                moveToRelative(-0.52f, 7.83f)
                curveToRelative(0.25f, -0.25f, 0.17f, -0.67f, -0.18f, -0.75f)
                arcToRelative(4f, 4f, 0f, false, false, -4.54f, 5.47f)
                lineToRelative(-3.74f, 3.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(3.74f, -3.74f)
                arcToRelative(4f, 4f, 0f, false, false, 5.47f, -4.54f)
                curveToRelative(-0.08f, -0.35f, -0.5f, -0.44f, -0.75f, -0.19f)
                lineToRelative(-1.74f, 1.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(1.74f, -1.75f)
                close()
            }
        }.build()
        return _ArrowTrendingWrench24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrendingWrench24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChartMultiple20: ImageVector
    get() {
        if (_ChartMultiple20 != null) {
            return _ChartMultiple20!!
        }
        _ChartMultiple20 = ImageVector.Builder(
            name = "ChartMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 8.54f)
                curveToRelative(0f, 0.26f, -0.22f, 0.46f, -0.48f, 0.46f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.48f)
                curveToRelative(0f, -0.26f, 0.2f, -0.48f, 0.46f, -0.48f)
                horizontalLineToRelative(0.04f)
                arcTo(6.5f, 6.5f, 0f, false, true, 17f, 8.5f)
                verticalLineToRelative(0.04f)
                close()
                moveTo(9f, 4.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.48f)
                arcTo(6f, 6f, 0f, false, false, 9f, 16f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, -1.73f)
                verticalLineTo(13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(0.92f)
                arcToRelative(6f, 6f, 0f, false, false, 0.06f, -0.5f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, -0.48f, -0.5f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(8f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-4f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _ChartMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ChartMultiple20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChartMultiple20: ImageVector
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
                moveTo(16.52f, 9f)
                curveToRelative(0.26f, 0f, 0.48f, -0.2f, 0.48f, -0.46f)
                verticalLineTo(8.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10.5f, 2f)
                horizontalLineToRelative(-0.04f)
                arcToRelative(0.47f, 0.47f, 0f, false, false, -0.46f, 0.48f)
                verticalLineTo(8.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6.02f)
                close()
                moveTo(11f, 3.02f)
                arcTo(5.5f, 5.5f, 0f, false, true, 15.98f, 8f)
                horizontalLineTo(11f)
                verticalLineTo(3.02f)
                close()
                moveTo(8f, 9f)
                verticalLineTo(5.1f)
                arcTo(5f, 5f, 0f, false, false, 9f, 15f)
                verticalLineToRelative(1f)
                arcToRelative(6f, 6f, 0f, false, true, -0.5f, -11.98f)
                curveToRelative(0.28f, -0.02f, 0.5f, 0.2f, 0.5f, 0.48f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.48f, 0.5f)
                arcToRelative(6f, 6f, 0f, false, true, -0.06f, 0.5f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(9f, 1f)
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

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChartMultiple16: ImageVector
    get() {
        if (_ChartMultiple16 != null) {
            return _ChartMultiple16!!
        }
        _ChartMultiple16 = ImageVector.Builder(
            name = "ChartMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 0.87f, -1.65f)
                arcTo(5.57f, 5.57f, 0f, false, false, 7.43f, 1f)
                curveToRelative(-0.24f, 0f, -0.43f, 0.2f, -0.43f, 0.45f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(12f)
                close()
                moveTo(8f, 2.04f)
                curveToRelative(2.07f, 0.25f, 3.7f, 1.9f, 3.96f, 3.96f)
                horizontalLineTo(8f)
                verticalLineTo(2.04f)
                close()
                moveTo(1f, 7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5f, 5.48f)
                verticalLineToRelative(-1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1f, -8.72f)
                verticalLineTo(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -0.36f, 0.1f, -0.7f, 0.27f, -1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(2.57f)
                curveToRelative(0f, -0.3f, -0.25f, -0.53f, -0.54f, -0.47f)
                arcTo(5.5f, 5.5f, 0f, false, false, 1f, 7.5f)
                close()
                moveTo(14f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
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
        return _ChartMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ChartMultiple16: ImageVector? = null

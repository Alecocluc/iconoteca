package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChartMultiple32: ImageVector
    get() {
        if (_ChartMultiple32 != null) {
            return _ChartMultiple32!!
        }
        _ChartMultiple32 = ImageVector.Builder(
            name = "ChartMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.95f, 2.01f)
                lineTo(17.5f, 2f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 10.49f, 11.05f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.95f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.01f)
                arcToRelative(1f, 1f, 0f, false, true, 0.95f, -1f)
                close()
                moveToRelative(1.05f, 2f)
                verticalLineTo(12f)
                horizontalLineToRelative(7.99f)
                arcTo(8.5f, 8.5f, 0f, false, false, 18f, 4.01f)
                close()
                moveToRelative(-4f, 3.53f)
                curveToRelative(0f, -0.84f, -0.72f, -1.58f, -1.63f, -1.48f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 3.13f, 20.75f)
                verticalLineToRelative(-2.04f)
                arcTo(8.52f, 8.52f, 0f, false, true, 5f, 16.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 7f, -8.37f)
                verticalLineTo(13f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(4.87f)
                curveToRelative(-0.1f, 0.58f, -0.27f, 1.14f, -0.48f, 1.67f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.42f, -1.17f)
                curveToRelative(0.05f, -0.28f, 0.1f, -0.57f, 0.13f, -0.87f)
                curveToRelative(0.1f, -0.91f, -0.64f, -1.63f, -1.48f, -1.63f)
                horizontalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7.54f)
                close()
                moveTo(27f, 18f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(18f)
                close()
                moveToRelative(-5f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(-3f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _ChartMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _ChartMultiple32: ImageVector? = null

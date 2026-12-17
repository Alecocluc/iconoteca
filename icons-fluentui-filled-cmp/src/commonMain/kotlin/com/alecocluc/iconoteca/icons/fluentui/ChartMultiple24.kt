package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChartMultiple24: ImageVector
    get() {
        if (_ChartMultiple24 != null) {
            return _ChartMultiple24!!
        }
        _ChartMultiple24 = ImageVector.Builder(
            name = "ChartMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 9.46f)
                verticalLineTo(9.4f)
                arcTo(7.43f, 7.43f, 0f, false, false, 12.46f, 2f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, -0.46f, 0.49f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7.02f)
                curveToRelative(0.26f, 0f, 0.48f, -0.2f, 0.48f, -0.46f)
                verticalLineToRelative(-0.08f)
                close()
                moveTo(10.5f, 4.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.48f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 1.05f, 14.96f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 17.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.57f, -2.5f)
                curveToRelative(0.23f, -0.63f, 0.37f, -1.3f, 0.41f, -2f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, -0.48f, -0.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(9.5f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-8f)
                close()
                moveTo(17.5f, 15f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(-4f, 3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _ChartMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ChartMultiple24: ImageVector? = null

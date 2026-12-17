package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppsList20: ImageVector
    get() {
        if (_AppsList20 != null) {
            return _AppsList20!!
        }
        _AppsList20 = ImageVector.Builder(
            name = "AppsList20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-6f, -1f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 16.5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -6f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(1f)
                curveTo(5.33f, 8f, 6f, 8.67f, 6f, 9.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -6f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(1f)
                curveTo(5.33f, 2f, 6f, 2.67f, 6f, 3.5f)
                verticalLineToRelative(1f)
                curveTo(6f, 5.33f, 5.33f, 6f, 4.5f, 6f)
                horizontalLineToRelative(-1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 4.5f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _AppsList20!!
    }

@Suppress("ObjectPropertyName")
private var _AppsList20: ImageVector? = null

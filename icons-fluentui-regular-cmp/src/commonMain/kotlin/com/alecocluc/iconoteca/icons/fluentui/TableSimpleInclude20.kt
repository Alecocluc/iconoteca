package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleInclude20: ImageVector
    get() {
        if (_TableSimpleInclude20 != null) {
            return _TableSimpleInclude20!!
        }
        _TableSimpleInclude20 = ImageVector.Builder(
            name = "TableSimpleInclude20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(3.63f)
                arcToRelative(2.74f, 2.74f, 0f, false, false, -1f, -0.53f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4.6f)
                curveToRelative(-0.37f, 0.1f, -0.71f, 0.29f, -1f, 0.53f)
                verticalLineTo(4f)
                horizontalLineToRelative(-4f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5.13f)
                curveToRelative(-0.24f, 0.29f, -0.42f, 0.63f, -0.53f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.1f)
                curveToRelative(0.1f, 0.37f, 0.29f, 0.71f, 0.53f, 1f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(6.5f, 5.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(4f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _TableSimpleInclude20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleInclude20: ImageVector? = null

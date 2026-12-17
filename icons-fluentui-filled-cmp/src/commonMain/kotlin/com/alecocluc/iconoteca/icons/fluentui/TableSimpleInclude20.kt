package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleInclude20: ImageVector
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
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.11f, -0.14f, 0.23f, -0.26f, 0.37f, -0.37f)
                verticalLineTo(3f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(3f, 10.5f)
                horizontalLineToRelative(5.6f)
                curveToRelative(-0.06f, 0.24f, -0.1f, 0.49f, -0.1f, 0.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.66f, 0.24f, 1.27f, 0.63f, 1.75f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(14f, -5f)
                verticalLineToRelative(3.63f)
                arcToRelative(2.74f, 2.74f, 0f, false, false, -1.75f, -0.63f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.26f, 0f, -0.51f, 0.04f, -0.75f, 0.1f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                close()
                moveToRelative(-7.5f, 5.75f)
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

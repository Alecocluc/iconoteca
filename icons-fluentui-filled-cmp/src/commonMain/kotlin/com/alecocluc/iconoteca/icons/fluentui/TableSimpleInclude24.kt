package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleInclude24: ImageVector
    get() {
        if (_TableSimpleInclude24 != null) {
            return _TableSimpleInclude24!!
        }
        _TableSimpleInclude24 = ImageVector.Builder(
            name = "TableSimpleInclude24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11.25f)
                horizontalLineToRelative(-0.15f)
                curveToRelative(-0.6f, -0.62f, -1.43f, -1f, -2.35f, -1f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.26f, 0f, -0.5f, 0.03f, -0.75f, 0.09f)
                verticalLineTo(3f)
                horizontalLineToRelative(5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5f)
                close()
                moveTo(10.25f, 13.5f)
                curveToRelative(0f, -0.26f, 0.03f, -0.5f, 0.09f, -0.75f)
                horizontalLineTo(3f)
                verticalLineToRelative(5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.15f)
                curveToRelative(-0.62f, -0.6f, -1f, -1.43f, -1f, -2.35f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0.9f, -2.25f)
                lineToRelative(0.1f, -0.1f)
                verticalLineTo(3f)
                horizontalLineToRelative(-5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(8.15f)
                close()
                moveToRelative(0.1f, 2.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _TableSimpleInclude24!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleInclude24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleExclude24: ImageVector
    get() {
        if (_TableSimpleExclude24 != null) {
            return _TableSimpleExclude24!!
        }
        _TableSimpleExclude24 = ImageVector.Builder(
            name = "TableSimpleExclude24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 2f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(7.5f)
                horizontalLineTo(2f)
                verticalLineTo(5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                close()
                moveTo(2f, 11f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineTo(9.5f)
                verticalLineTo(11f)
                horizontalLineTo(2f)
                close()
                moveToRelative(16.5f, -1.5f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(11f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-6f, 5.25f)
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
        return _TableSimpleExclude24!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleExclude24: ImageVector? = null

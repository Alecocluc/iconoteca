package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleExclude48: ImageVector
    get() {
        if (_TableSimpleExclude48 != null) {
            return _TableSimpleExclude48!!
        }
        _TableSimpleExclude48 = ImageVector.Builder(
            name = "TableSimpleExclude48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 4f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 10.25f)
                verticalLineToRelative(8.25f)
                horizontalLineToRelative(14.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(-8.25f)
                close()
                moveTo(4f, 29.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(14.5f)
                verticalLineToRelative(14.5f)
                horizontalLineToRelative(-8.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 29.25f)
                close()
                moveToRelative(31.5f, -19f)
                verticalLineToRelative(8.25f)
                horizontalLineTo(21f)
                verticalLineTo(4f)
                horizontalLineToRelative(8.25f)
                curveToRelative(3.45f, 0f, 6.25f, 2.8f, 6.25f, 6.25f)
                close()
                moveToRelative(-10.5f, 19f)
                curveTo(25f, 26.9f, 26.9f, 25f, 29.25f, 25f)
                horizontalLineToRelative(10.5f)
                curveTo(42.1f, 25f, 44f, 26.9f, 44f, 29.25f)
                verticalLineToRelative(10.5f)
                curveTo(44f, 42.1f, 42.1f, 44f, 39.75f, 44f)
                horizontalLineToRelative(-10.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 25f, 39.75f)
                verticalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _TableSimpleExclude48!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleExclude48: ImageVector? = null

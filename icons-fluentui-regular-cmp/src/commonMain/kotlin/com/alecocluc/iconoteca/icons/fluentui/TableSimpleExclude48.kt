package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleExclude48: ImageVector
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
                moveTo(4f, 10.25f)
                curveTo(4f, 6.8f, 6.8f, 4f, 10.25f, 4f)
                horizontalLineToRelative(19f)
                curveToRelative(3.45f, 0f, 6.25f, 2.8f, 6.25f, 6.25f)
                verticalLineTo(21f)
                horizontalLineTo(21f)
                verticalLineToRelative(14.5f)
                horizontalLineTo(10.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 29.25f)
                verticalLineToRelative(-19f)
                close()
                moveToRelative(29f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(21f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-8.25f)
                close()
                moveTo(18.5f, 6.5f)
                horizontalLineToRelative(-8.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(8.25f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-12f)
                close()
                moveToRelative(-12f, 22.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 10.25f, 33f)
                horizontalLineToRelative(8.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(-12f)
                verticalLineToRelative(8.25f)
                close()
                moveToRelative(18.5f, 0f)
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

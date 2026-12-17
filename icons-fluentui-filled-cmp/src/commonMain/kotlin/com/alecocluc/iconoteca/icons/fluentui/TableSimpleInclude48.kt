package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleInclude48: ImageVector
    get() {
        if (_TableSimpleInclude48 != null) {
            return _TableSimpleInclude48!!
        }
        _TableSimpleInclude48 = ImageVector.Builder(
            name = "TableSimpleInclude48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 10.75f, 6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(16.75f)
                horizontalLineTo(6f)
                verticalLineToRelative(-12f)
                close()
                moveToRelative(0f, 14.5f)
                verticalLineToRelative(12f)
                arcTo(4.75f, 4.75f, 0f, false, false, 10.75f, 42f)
                horizontalLineToRelative(11.92f)
                arcTo(6.23f, 6.23f, 0f, false, true, 21f, 37.75f)
                verticalLineToRelative(-10.5f)
                curveToRelative(0f, -0.7f, 0.11f, -1.37f, 0.33f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(36f, -14.5f)
                verticalLineToRelative(11.92f)
                arcTo(6.23f, 6.23f, 0f, false, false, 37.75f, 21f)
                horizontalLineToRelative(-10.5f)
                curveToRelative(-0.7f, 0f, -1.37f, 0.11f, -2f, 0.33f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                arcTo(4.75f, 4.75f, 0f, false, true, 42f, 10.75f)
                close()
                moveToRelative(-19f, 16.5f)
                curveTo(23f, 24.9f, 24.9f, 23f, 27.25f, 23f)
                horizontalLineToRelative(10.5f)
                curveTo(40.1f, 23f, 42f, 24.9f, 42f, 27.25f)
                verticalLineToRelative(10.5f)
                curveTo(42f, 40.1f, 40.1f, 42f, 37.75f, 42f)
                horizontalLineToRelative(-10.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 23f, 37.75f)
                verticalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _TableSimpleInclude48!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleInclude48: ImageVector? = null

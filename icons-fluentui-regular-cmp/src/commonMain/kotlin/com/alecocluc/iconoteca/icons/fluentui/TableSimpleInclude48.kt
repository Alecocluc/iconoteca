package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleInclude48: ImageVector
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
                moveTo(11.25f, 6f)
                horizontalLineToRelative(25.5f)
                curveTo(39.65f, 6f, 42f, 8.35f, 42f, 11.25f)
                verticalLineToRelative(11.42f)
                arcToRelative(6.24f, 6.24f, 0f, false, false, -2.5f, -1.42f)
                verticalLineToRelative(-10f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineTo(25.5f)
                verticalLineToRelative(12.75f)
                curveToRelative(-0.95f, 0.27f, -1.8f, 0.77f, -2.5f, 1.42f)
                verticalLineTo(8.5f)
                horizontalLineTo(11.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineToRelative(11.5f)
                horizontalLineToRelative(14.41f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -1.58f, 2.5f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(11.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(10f)
                curveToRelative(0.27f, 0.95f, 0.77f, 1.8f, 1.42f, 2.5f)
                horizontalLineTo(11.25f)
                arcTo(5.25f, 5.25f, 0f, false, true, 6f, 36.75f)
                verticalLineToRelative(-25.5f)
                curveTo(6f, 8.35f, 8.35f, 6f, 11.25f, 6f)
                close()
                moveTo(23f, 27.25f)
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

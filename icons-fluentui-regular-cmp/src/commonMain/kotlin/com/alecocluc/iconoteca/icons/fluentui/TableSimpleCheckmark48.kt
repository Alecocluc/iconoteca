package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleCheckmark48: ImageVector
    get() {
        if (_TableSimpleCheckmark48 != null) {
            return _TableSimpleCheckmark48!!
        }
        _TableSimpleCheckmark48 = ImageVector.Builder(
            name = "TableSimpleCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(8.5f, 12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(14.25f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-10.5f)
                close()
                moveToRelative(16.75f, 10.5f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(10.5f)
                horizontalLineTo(25.25f)
                close()
                moveTo(8.5f, 25.25f)
                horizontalLineToRelative(14.25f)
                verticalLineTo(39.5f)
                horizontalLineToRelative(-10.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-10.5f)
                close()
                moveToRelative(28.88f, 3.62f)
                curveToRelative(0.49f, 0.48f, 0.49f, 1.28f, 0f, 1.76f)
                lineToRelative(-5.5f, 5.5f)
                curveToRelative(-0.49f, 0.5f, -1.28f, 0.5f, -1.77f, 0f)
                lineToRelative(-2.74f, -2.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.77f)
                lineTo(31f, 33.48f)
                lineToRelative(4.61f, -4.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark48: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleCheckmark48: ImageVector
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
                moveTo(12f, 6f)
                horizontalLineToRelative(10.75f)
                verticalLineToRelative(16.75f)
                horizontalLineTo(6f)
                verticalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
                moveTo(6f, 25.25f)
                horizontalLineToRelative(16.75f)
                verticalLineTo(42f)
                horizontalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(25.25f)
                close()
                moveToRelative(19.25f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(36f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(25.25f)
                horizontalLineTo(25.25f)
                close()
                moveToRelative(0f, -19.25f)
                verticalLineToRelative(16.75f)
                horizontalLineTo(42f)
                verticalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(25.25f)
                close()
                moveToRelative(13.13f, 25.63f)
                lineToRelative(-5.5f, 5.5f)
                curveToRelative(-0.49f, 0.5f, -1.28f, 0.5f, -1.77f, 0f)
                lineToRelative(-2.74f, -2.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.77f)
                lineTo(32f, 34.48f)
                lineToRelative(4.61f, -4.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 1.76f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark48: ImageVector? = null

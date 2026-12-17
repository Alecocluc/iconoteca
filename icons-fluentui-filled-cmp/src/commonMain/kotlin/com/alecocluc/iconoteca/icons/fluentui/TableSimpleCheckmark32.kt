package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleCheckmark32: ImageVector
    get() {
        if (_TableSimpleCheckmark32 != null) {
            return _TableSimpleCheckmark32!!
        }
        _TableSimpleCheckmark32 = ImageVector.Builder(
            name = "TableSimpleCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(12f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 24.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                close()
                moveTo(17f, 29f)
                verticalLineTo(17f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(7.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(17f)
                close()
                moveTo(29f, 7.5f)
                verticalLineTo(15f)
                horizontalLineTo(17f)
                verticalLineTo(3f)
                horizontalLineToRelative(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                close()
                moveToRelative(-2.54f, 14.46f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.42f)
                lineTo(22f, 23.6f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(3.76f, -3.75f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleCheckmark32: ImageVector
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
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(5f, 24.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(10f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                close()
                moveTo(5f, 15f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineTo(15f)
                verticalLineToRelative(10f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineTo(15f)
                horizontalLineTo(17f)
                close()
                moveToRelative(8.7f, 4.54f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3.74f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(1.29f, 1.3f)
                lineToRelative(3.04f, -3.05f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark32: ImageVector? = null

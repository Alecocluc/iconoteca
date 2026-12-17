package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleExclude32: ImageVector
    get() {
        if (_TableSimpleExclude32 != null) {
            return _TableSimpleExclude32!!
        }
        _TableSimpleExclude32 = ImageVector.Builder(
            name = "TableSimpleExclude32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 6.5f)
                verticalLineTo(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(14f)
                horizontalLineToRelative(8.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 19f, 2f)
                horizontalLineTo(6.5f)
                close()
                moveTo(12f, 14f)
                verticalLineToRelative(7.5f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineTo(4f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineTo(12f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(2f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineTo(12f)
                horizontalLineTo(14f)
                close()
                moveToRelative(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _TableSimpleExclude32!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleExclude32: ImageVector? = null

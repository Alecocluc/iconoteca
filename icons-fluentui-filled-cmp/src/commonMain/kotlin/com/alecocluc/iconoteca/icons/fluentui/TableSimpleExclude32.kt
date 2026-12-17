package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleExclude32: ImageVector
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
                horizontalLineTo(12f)
                verticalLineToRelative(10f)
                horizontalLineTo(2f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 2f)
                close()
                moveTo(2f, 14f)
                verticalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineTo(12f)
                verticalLineTo(14f)
                horizontalLineTo(2f)
                close()
                moveToRelative(21.5f, -2f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 19f, 2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(9.5f)
                close()
                moveTo(16f, 19f)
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

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleExclude28: ImageVector
    get() {
        if (_TableSimpleExclude28 != null) {
            return _TableSimpleExclude28!!
        }
        _TableSimpleExclude28 = ImageVector.Builder(
            name = "TableSimpleExclude28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(9f)
                horizontalLineTo(2f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 2f)
                close()
                moveTo(2f, 12.5f)
                verticalLineToRelative(5.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(-9f)
                horizontalLineTo(2f)
                close()
                moveTo(21.5f, 11f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 17.75f, 2f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(9f)
                close()
                moveTo(14f, 16.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16.75f, 14f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 26f, 16.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23.25f, 26f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14f, 23.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _TableSimpleExclude28!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleExclude28: ImageVector? = null

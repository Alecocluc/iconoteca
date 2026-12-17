package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeColumn20: ImageVector
    get() {
        if (_TableFreezeColumn20 != null) {
            return _TableFreezeColumn20!!
        }
        _TableFreezeColumn20 = ImageVector.Builder(
            name = "TableFreezeColumn20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineTo(12f)
                verticalLineToRelative(-4f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(14.5f, 17f)
                horizontalLineTo(13f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
                moveTo(13f, 8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-5f, 4f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(9f, -5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _TableFreezeColumn20!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumn20: ImageVector? = null

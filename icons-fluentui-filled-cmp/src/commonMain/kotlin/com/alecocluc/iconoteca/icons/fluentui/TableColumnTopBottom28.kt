package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableColumnTopBottom28: ImageVector
    get() {
        if (_TableColumnTopBottom28 != null) {
            return _TableColumnTopBottom28!!
        }
        _TableColumnTopBottom28 = ImageVector.Builder(
            name = "TableColumnTopBottom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                close()
                moveTo(3f, 11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 7.5f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(8f, 6.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-6f)
                verticalLineTo(25f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(25f)
                close()
                moveToRelative(6.5f, -8f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(25f)
                close()
                moveToRelative(0f, -7.5f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(25f)
                close()
                moveTo(17f, 3f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableColumnTopBottom28!!
    }

@Suppress("ObjectPropertyName")
private var _TableColumnTopBottom28: ImageVector? = null

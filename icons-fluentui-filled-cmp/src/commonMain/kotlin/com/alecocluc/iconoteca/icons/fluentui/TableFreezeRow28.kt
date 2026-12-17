package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeRow28: ImageVector
    get() {
        if (_TableFreezeRow28 != null) {
            return _TableFreezeRow28!!
        }
        _TableFreezeRow28 = ImageVector.Builder(
            name = "TableFreezeRow28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 4.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineTo(25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(3f, 21.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(6.5f)
                verticalLineTo(25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                close()
                moveTo(17f, 25f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(25f)
                close()
                moveToRelative(4.25f, 0f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                close()
                moveTo(11f, 17f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableFreezeRow28!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeRow28: ImageVector? = null

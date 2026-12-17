package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeColumn28: ImageVector
    get() {
        if (_TableFreezeColumn28 != null) {
            return _TableFreezeColumn28!!
        }
        _TableFreezeColumn28 = ImageVector.Builder(
            name = "TableFreezeColumn28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(11f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(17f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(21.25f, 25f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                close()
                moveTo(25f, 11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(25f)
                close()
                moveToRelative(0f, -4.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                close()
                moveTo(17f, 17f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableFreezeColumn28!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumn28: ImageVector? = null

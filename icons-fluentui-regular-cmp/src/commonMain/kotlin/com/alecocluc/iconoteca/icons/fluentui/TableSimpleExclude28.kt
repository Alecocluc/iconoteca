package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleExclude28: ImageVector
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
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 5.75f)
                verticalLineToRelative(12f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(5.75f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 17.75f, 2f)
                horizontalLineToRelative(-12f)
                close()
                moveTo(11f, 12.5f)
                verticalLineTo(20f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(12.5f)
                horizontalLineTo(11f)
                close()
                moveToRelative(0f, -1.5f)
                horizontalLineTo(3.5f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(11f)
                verticalLineTo(11f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(5.25f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(1.5f, 5.75f)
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

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimpleExclude20: ImageVector
    get() {
        if (_TableSimpleExclude20 != null) {
            return _TableSimpleExclude20!!
        }
        _TableSimpleExclude20 = ImageVector.Builder(
            name = "TableSimpleExclude20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(8f, 9f)
                verticalLineToRelative(5f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                horizontalLineTo(9f)
                close()
                moveToRelative(2f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _TableSimpleExclude20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleExclude20: ImageVector? = null

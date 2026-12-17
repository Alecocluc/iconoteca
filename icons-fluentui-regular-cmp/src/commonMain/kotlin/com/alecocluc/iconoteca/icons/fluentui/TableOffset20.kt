package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableOffset20: ImageVector
    get() {
        if (_TableOffset20 != null) {
            return _TableOffset20!!
        }
        _TableOffset20 = ImageVector.Builder(
            name = "TableOffset20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(16f, 12f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-3f, 1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-1f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-8f, -1f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, -5f)
                verticalLineTo(5.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                horizontalLineTo(12f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, -1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _TableOffset20!!
    }

@Suppress("ObjectPropertyName")
private var _TableOffset20: ImageVector? = null

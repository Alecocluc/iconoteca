package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeColumn16: ImageVector
    get() {
        if (_TableFreezeColumn16 != null) {
            return _TableFreezeColumn16!!
        }
        _TableFreezeColumn16 = ImageVector.Builder(
            name = "TableFreezeColumn16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(10f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(6f, 6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5f, 5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(3f, -1f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0f, -5.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(2f)
                horizontalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                close()
            }
        }.build()
        return _TableFreezeColumn16!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumn16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableFreezeRow20: ImageVector
    get() {
        if (_TableFreezeRow20 != null) {
            return _TableFreezeRow20!!
        }
        _TableFreezeRow20 = ImageVector.Builder(
            name = "TableFreezeRow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                close()
                moveTo(4f, 12f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, -5f)
                horizontalLineTo(4f)
                verticalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.5f, 4f)
                horizontalLineToRelative(9.14f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 5.5f)
                verticalLineTo(7f)
                close()
                moveTo(8f, 8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                close()
                moveToRelative(-4f, 6.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                close()
                moveToRelative(8f, -1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(4f, -5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0f, 5f)
                verticalLineTo(14.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14.5f, 16f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _TableFreezeRow20!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeRow20: ImageVector? = null

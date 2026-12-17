package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimple16: ImageVector
    get() {
        if (_TableSimple16 != null) {
            return _TableSimple16!!
        }
        _TableSimple16 = ImageVector.Builder(
            name = "TableSimple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(3f, 6.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(3f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineTo(14f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(5.5f, -1f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _TableSimple16!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple16: ImageVector? = null

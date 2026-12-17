package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimple20: ImageVector
    get() {
        if (_TableSimple20 != null) {
            return _TableSimple20!!
        }
        _TableSimple20 = ImageVector.Builder(
            name = "TableSimple20",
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
                verticalLineToRelative(4f)
                horizontalLineToRelative(6.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(4f, 7.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineTo(17f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(6.5f, -1f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _TableSimple20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple20: ImageVector? = null

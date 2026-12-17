package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableSimple32: ImageVector
    get() {
        if (_TableSimple32 != null) {
            return _TableSimple32!!
        }
        _TableSimple32 = ImageVector.Builder(
            name = "TableSimple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                close()
                moveTo(16.5f, 28f)
                horizontalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-8f)
                horizontalLineTo(16.5f)
                verticalLineTo(28f)
                close()
                moveToRelative(-1f, -11.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(8f)
                verticalLineTo(16.5f)
                close()
                moveToRelative(1f, -1f)
                horizontalLineTo(28f)
                verticalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(11.5f)
                close()
                moveTo(15.5f, 4f)
                horizontalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(11.5f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _TableSimple32!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple32: ImageVector? = null

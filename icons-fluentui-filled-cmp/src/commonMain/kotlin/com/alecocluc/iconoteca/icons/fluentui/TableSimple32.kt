package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimple32: ImageVector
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
                moveTo(17f, 29f)
                horizontalLineToRelative(7.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(17f)
                horizontalLineTo(17f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(0f, -14f)
                horizontalLineToRelative(12f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineTo(17f)
                verticalLineToRelative(12f)
                close()
                moveTo(15f, 3f)
                verticalLineToRelative(12f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineTo(15f)
                close()
                moveToRelative(0f, 14f)
                verticalLineToRelative(12f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _TableSimple32!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimple28: ImageVector
    get() {
        if (_TableSimple28 != null) {
            return _TableSimple28!!
        }
        _TableSimple28 = ImageVector.Builder(
            name = "TableSimple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(10.25f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(6.5f)
                verticalLineTo(14.75f)
                horizontalLineTo(3f)
                close()
                moveTo(14.75f, 25f)
                horizontalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25f, 21.25f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(14.75f)
                verticalLineTo(25f)
                close()
                moveTo(25f, 13.25f)
                verticalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(10.25f)
                horizontalLineTo(25f)
                close()
            }
        }.build()
        return _TableSimple28!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple28: ImageVector? = null

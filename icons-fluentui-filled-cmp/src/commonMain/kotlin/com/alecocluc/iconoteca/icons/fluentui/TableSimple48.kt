package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimple48: ImageVector
    get() {
        if (_TableSimple48 != null) {
            return _TableSimple48!!
        }
        _TableSimple48 = ImageVector.Builder(
            name = "TableSimple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 10.75f, 6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(16.75f)
                horizontalLineTo(6f)
                verticalLineToRelative(-12f)
                close()
                moveToRelative(0f, 14.5f)
                verticalLineToRelative(12f)
                arcTo(4.75f, 4.75f, 0f, false, false, 10.75f, 42f)
                horizontalLineToRelative(12f)
                verticalLineTo(25.25f)
                horizontalLineTo(6f)
                close()
                moveTo(25.25f, 42f)
                horizontalLineToRelative(12f)
                arcTo(4.75f, 4.75f, 0f, false, false, 42f, 37.25f)
                verticalLineToRelative(-12f)
                horizontalLineTo(25.25f)
                verticalLineTo(42f)
                close()
                moveTo(42f, 22.75f)
                verticalLineToRelative(-12f)
                arcTo(4.75f, 4.75f, 0f, false, false, 37.25f, 6f)
                horizontalLineToRelative(-12f)
                verticalLineToRelative(16.75f)
                horizontalLineTo(42f)
                close()
            }
        }.build()
        return _TableSimple48!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple48: ImageVector? = null

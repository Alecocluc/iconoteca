package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleCheckmark16: ImageVector
    get() {
        if (_TableSimpleCheckmark16 != null) {
            return _TableSimpleCheckmark16!!
        }
        _TableSimpleCheckmark16 = ImageVector.Builder(
            name = "TableSimpleCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 14f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8.5f)
                verticalLineTo(14f)
                close()
                moveToRelative(0f, -6.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5.5f)
                close()
                moveTo(7.5f, 2f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(3f)
                close()
                moveTo(2f, 11.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                close()
                moveToRelative(10.85f, -0.65f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-0.75f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.4f, 0.4f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _TableSimpleCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleCheckmark16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableSimple28: ImageVector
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
                moveTo(6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                close()
                moveToRelative(6.5f, 1.5f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(8.75f)
                verticalLineTo(4.5f)
                close()
                moveTo(4.5f, 14.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(-8.75f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(10.25f, 8.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(-8.75f)
                verticalLineToRelative(8.75f)
                close()
                moveToRelative(8.75f, -10.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(8.75f)
                horizontalLineToRelative(8.75f)
                close()
            }
        }.build()
        return _TableSimple28!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimple28: ImageVector? = null

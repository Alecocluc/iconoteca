package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Glance48: ImageVector
    get() {
        if (_Glance48 != null) {
            return _Glance48!!
        }
        _Glance48 = ImageVector.Builder(
            name = "Glance48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 10.25f)
                verticalLineToRelative(11.5f)
                curveTo(6f, 24.1f, 7.9f, 26f, 10.25f, 26f)
                horizontalLineToRelative(7.5f)
                curveTo(20.1f, 26f, 22f, 24.1f, 22f, 21.75f)
                verticalLineToRelative(-11.5f)
                curveTo(22f, 7.9f, 20.1f, 6f, 17.75f, 6f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(6f, 34.25f)
                curveTo(6f, 31.9f, 7.9f, 30f, 10.25f, 30f)
                horizontalLineToRelative(7.5f)
                curveTo(20.1f, 30f, 22f, 31.9f, 22f, 34.25f)
                verticalLineToRelative(3.5f)
                curveTo(22f, 40.1f, 20.1f, 42f, 17.75f, 42f)
                horizontalLineToRelative(-7.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 6f, 37.75f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(20f, -24f)
                curveTo(26f, 7.9f, 27.9f, 6f, 30.25f, 6f)
                horizontalLineToRelative(7.5f)
                curveTo(40.1f, 6f, 42f, 7.9f, 42f, 10.25f)
                verticalLineToRelative(3.5f)
                curveTo(42f, 16.1f, 40.1f, 18f, 37.75f, 18f)
                horizontalLineToRelative(-7.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 26f, 13.75f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(0f, 16f)
                curveTo(26f, 23.9f, 27.9f, 22f, 30.25f, 22f)
                horizontalLineToRelative(7.5f)
                curveTo(40.1f, 22f, 42f, 23.9f, 42f, 26.25f)
                verticalLineToRelative(11.5f)
                curveTo(42f, 40.1f, 40.1f, 42f, 37.75f, 42f)
                horizontalLineToRelative(-7.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 26f, 37.75f)
                verticalLineToRelative(-11.5f)
                close()
            }
        }.build()
        return _Glance48!!
    }

@Suppress("ObjectPropertyName")
private var _Glance48: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlanceHorizontal48: ImageVector
    get() {
        if (_GlanceHorizontal48 != null) {
            return _GlanceHorizontal48!!
        }
        _GlanceHorizontal48 = ImageVector.Builder(
            name = "GlanceHorizontal48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10.25f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineToRelative(11.5f)
                curveTo(24.1f, 6f, 26f, 7.9f, 26f, 10.25f)
                verticalLineToRelative(7.5f)
                curveTo(26f, 20.1f, 24.1f, 22f, 21.75f, 22f)
                horizontalLineToRelative(-11.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 6f, 17.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(34.25f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 30f, 10.25f)
                verticalLineToRelative(7.5f)
                curveTo(30f, 20.1f, 31.9f, 22f, 34.25f, 22f)
                horizontalLineToRelative(3.5f)
                curveTo(40.1f, 22f, 42f, 20.1f, 42f, 17.75f)
                verticalLineToRelative(-7.5f)
                curveTo(42f, 7.9f, 40.1f, 6f, 37.75f, 6f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-24f, 20f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 30.25f)
                verticalLineToRelative(7.5f)
                curveTo(6f, 40.1f, 7.9f, 42f, 10.25f, 42f)
                horizontalLineToRelative(3.5f)
                curveTo(16.1f, 42f, 18f, 40.1f, 18f, 37.75f)
                verticalLineToRelative(-7.5f)
                curveTo(18f, 27.9f, 16.1f, 26f, 13.75f, 26f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(16f, 0f)
                arcTo(4.25f, 4.25f, 0f, false, false, 22f, 30.25f)
                verticalLineToRelative(7.5f)
                curveTo(22f, 40.1f, 23.9f, 42f, 26.25f, 42f)
                horizontalLineToRelative(11.5f)
                curveTo(40.1f, 42f, 42f, 40.1f, 42f, 37.75f)
                verticalLineToRelative(-7.5f)
                curveTo(42f, 27.9f, 40.1f, 26f, 37.75f, 26f)
                horizontalLineToRelative(-11.5f)
                close()
            }
        }.build()
        return _GlanceHorizontal48!!
    }

@Suppress("ObjectPropertyName")
private var _GlanceHorizontal48: ImageVector? = null

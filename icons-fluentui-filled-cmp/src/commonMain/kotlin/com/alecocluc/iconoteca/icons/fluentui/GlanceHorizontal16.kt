package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlanceHorizontal16: ImageVector
    get() {
        if (_GlanceHorizontal16 != null) {
            return _GlanceHorizontal16!!
        }
        _GlanceHorizontal16 = ImageVector.Builder(
            name = "GlanceHorizontal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 2f)
                curveTo(2.78f, 2f, 2f, 2.78f, 2f, 3.75f)
                verticalLineToRelative(2.5f)
                curveTo(2f, 7.22f, 2.78f, 8f, 3.75f, 8f)
                horizontalLineToRelative(3.5f)
                curveTo(8.22f, 8f, 9f, 7.22f, 9f, 6.25f)
                verticalLineToRelative(-2.5f)
                curveTo(9f, 2.78f, 8.22f, 2f, 7.25f, 2f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(5f, 7f)
                curveTo(7.78f, 9f, 7f, 9.78f, 7f, 10.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-1.5f)
                curveTo(14f, 9.78f, 13.22f, 9f, 12.25f, 9f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-5f, 0f)
                curveTo(2.78f, 9f, 2f, 9.78f, 2f, 10.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(0.5f)
                curveTo(5.22f, 14f, 6f, 13.22f, 6f, 12.25f)
                verticalLineToRelative(-1.5f)
                curveTo(6f, 9.78f, 5.22f, 9f, 4.25f, 9f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(8f, -7f)
                curveTo(10.78f, 2f, 10f, 2.78f, 10f, 3.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(0.5f)
                curveTo(13.22f, 8f, 14f, 7.22f, 14f, 6.25f)
                verticalLineToRelative(-2.5f)
                curveTo(14f, 2.78f, 13.22f, 2f, 12.25f, 2f)
                horizontalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _GlanceHorizontal16!!
    }

@Suppress("ObjectPropertyName")
private var _GlanceHorizontal16: ImageVector? = null

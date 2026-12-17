package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlanceHorizontal24: ImageVector
    get() {
        if (_GlanceHorizontal24 != null) {
            return _GlanceHorizontal24!!
        }
        _GlanceHorizontal24 = ImageVector.Builder(
            name = "GlanceHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4.75f)
                curveTo(13f, 3.8f, 12.22f, 3f, 11.25f, 3f)
                horizontalLineToRelative(-6.5f)
                curveTo(3.78f, 3f, 3f, 3.8f, 3f, 4.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-4.5f)
                close()
                moveTo(9f, 14.73f)
                curveToRelative(0f, -0.96f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.79f, -1.75f, 1.75f)
                verticalLineToRelative(4.52f)
                curveTo(3f, 20.2f, 3.78f, 21f, 4.75f, 21f)
                horizontalLineToRelative(2.49f)
                curveToRelative(0.97f, 0f, 1.75f, -0.79f, 1.75f, -1.75f)
                verticalLineToRelative(-4.52f)
                close()
                moveToRelative(12.01f, 0.02f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                verticalLineToRelative(4.65f)
                curveToRelative(0f, 0.96f, 0.78f, 1.75f, 1.74f, 1.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.79f, 1.75f, -1.75f)
                verticalLineToRelative(-4.5f)
                close()
                moveToRelative(0f, -10f)
                curveTo(21f, 3.8f, 20.22f, 3f, 19.25f, 3f)
                horizontalLineToRelative(-2.5f)
                curveTo(15.8f, 3f, 15f, 3.8f, 15f, 4.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, 0.79f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _GlanceHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _GlanceHorizontal24: ImageVector? = null

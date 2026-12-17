package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Glance16: ImageVector
    get() {
        if (_Glance16 != null) {
            return _Glance16!!
        }
        _Glance16 = ImageVector.Builder(
            name = "Glance16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-2.5f)
                curveTo(8.78f, 14f, 8f, 13.22f, 8f, 12.25f)
                verticalLineToRelative(-3.5f)
                curveTo(8f, 7.78f, 8.78f, 7f, 9.75f, 7f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(-7f, -5f)
                curveTo(7f, 8.22f, 6.22f, 9f, 5.25f, 9f)
                horizontalLineToRelative(-1.5f)
                curveTo(2.78f, 9f, 2f, 8.22f, 2f, 7.25f)
                verticalLineToRelative(-3.5f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(1.5f)
                curveTo(6.22f, 2f, 7f, 2.78f, 7f, 3.75f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(0f, 5f)
                curveTo(7f, 13.22f, 6.22f, 14f, 5.25f, 14f)
                horizontalLineToRelative(-1.5f)
                curveTo(2.78f, 14f, 2f, 13.22f, 2f, 12.25f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(7f, -8f)
                curveTo(14f, 5.22f, 13.22f, 6f, 12.25f, 6f)
                horizontalLineToRelative(-2.5f)
                curveTo(8.78f, 6f, 8f, 5.22f, 8f, 4.25f)
                verticalLineToRelative(-0.5f)
                curveTo(8f, 2.78f, 8.78f, 2f, 9.75f, 2f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _Glance16!!
    }

@Suppress("ObjectPropertyName")
private var _Glance16: ImageVector? = null

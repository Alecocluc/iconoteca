package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlanceHorizontal32: ImageVector
    get() {
        if (_GlanceHorizontal32 != null) {
            return _GlanceHorizontal32!!
        }
        _GlanceHorizontal32 = ImageVector.Builder(
            name = "GlanceHorizontal32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(5.5f)
                curveTo(3f, 13.55f, 4.46f, 15f, 6.25f, 15f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-5.5f)
                curveTo(18f, 4.45f, 16.54f, 3f, 14.75f, 3f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(11f, 15f)
                arcTo(3.25f, 3.25f, 0f, false, false, 14f, 21.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(7f, -15f)
                arcTo(3.25f, 3.25f, 0f, false, false, 21f, 6.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(1.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-5.5f)
                curveTo(29f, 4.45f, 27.54f, 3f, 25.75f, 3f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(-18f, 15f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 21.25f)
                verticalLineToRelative(4.5f)
                curveTo(3f, 27.55f, 4.46f, 29f, 6.25f, 29f)
                horizontalLineToRelative(1.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-4.5f)
                curveTo(11f, 19.45f, 9.54f, 18f, 7.75f, 18f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _GlanceHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _GlanceHorizontal32: ImageVector? = null

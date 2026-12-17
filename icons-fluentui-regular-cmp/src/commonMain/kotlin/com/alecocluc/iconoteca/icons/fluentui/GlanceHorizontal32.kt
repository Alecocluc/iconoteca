package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlanceHorizontal32: ImageVector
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
                moveTo(5f, 6.25f)
                curveTo(5f, 5.56f, 5.56f, 5f, 6.25f, 5f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-8.5f)
                curveTo(5.56f, 13f, 5f, 12.44f, 5f, 11.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(17.25f, 18f)
                arcTo(3.25f, 3.25f, 0f, false, false, 14f, 21.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(16f, 21.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-4.5f)
                close()
                moveToRelative(5f, -15f)
                curveTo(21f, 4.45f, 22.46f, 3f, 24.25f, 3f)
                horizontalLineToRelative(1.5f)
                curveTo(27.55f, 3f, 29f, 4.46f, 29f, 6.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-1.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 21f, 11.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(24.25f, 5f)
                curveTo(23.56f, 5f, 23f, 5.56f, 23f, 6.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                curveTo(27f, 5.56f, 26.44f, 5f, 25.75f, 5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(-18f, 13f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 21.25f)
                verticalLineToRelative(4.5f)
                curveTo(3f, 27.55f, 4.46f, 29f, 6.25f, 29f)
                horizontalLineToRelative(1.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-4.5f)
                curveTo(11f, 19.45f, 9.54f, 18f, 7.75f, 18f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(5f, 21.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.5f)
                curveTo(9f, 26.44f, 8.44f, 27f, 7.75f, 27f)
                horizontalLineToRelative(-1.5f)
                curveTo(5.56f, 27f, 5f, 26.44f, 5f, 25.75f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _GlanceHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _GlanceHorizontal32: ImageVector? = null

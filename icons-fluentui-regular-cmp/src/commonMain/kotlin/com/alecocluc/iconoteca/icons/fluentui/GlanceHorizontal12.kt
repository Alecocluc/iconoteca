package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlanceHorizontal12: ImageVector
    get() {
        if (_GlanceHorizontal12 != null) {
            return _GlanceHorizontal12!!
        }
        _GlanceHorizontal12 = ImageVector.Builder(
            name = "GlanceHorizontal12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 4.5f)
                verticalLineToRelative(-2f)
                curveTo(1f, 1.67f, 1.67f, 1f, 2.5f, 1f)
                horizontalLineToRelative(3f)
                curveTo(6.33f, 1f, 7f, 1.67f, 7f, 2.5f)
                verticalLineToRelative(2f)
                curveTo(7f, 5.33f, 6.33f, 6f, 5.5f, 6f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(2f, 4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                close()
                moveTo(6.5f, 11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 9.5f)
                verticalLineToRelative(-1f)
                curveTo(5f, 7.67f, 5.67f, 7f, 6.5f, 7f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(6f, 9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(2f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(1.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveToRelative(-7f, 6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveTo(2f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _GlanceHorizontal12!!
    }

@Suppress("ObjectPropertyName")
private var _GlanceHorizontal12: ImageVector? = null

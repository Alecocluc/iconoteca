package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Trophy20: ImageVector
    get() {
        if (_Trophy20 != null) {
            return _Trophy20!!
        }
        _Trophy20 = ImageVector.Builder(
            name = "Trophy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                arcToRelative(3f, 3f, 0f, false, false, 2.6f, 2.97f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.9f, 3.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.27f, 0.23f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.9f, -3.5f)
                arcTo(3f, 3f, 0f, false, false, 17f, 7f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.68f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(-1f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                verticalLineTo(7f)
                close()
                moveToRelative(1.5f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3.93f)
                arcTo(2f, 2f, 0f, false, true, 4f, 7f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(10f, 0f)
                horizontalLineToRelative(1f)
                curveToRelative(0.27f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -1.5f, 1.94f)
                verticalLineTo(5f)
                close()
                moveToRelative(-1f, -1f)
                verticalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0.16f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(-7f, 12.97f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Trophy20!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy20: ImageVector? = null

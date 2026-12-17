package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Trophy20: ImageVector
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
                moveTo(5.5f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineToRelative(1f)
                curveToRelative(0.82f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, 2.97f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.9f, 3.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.9f, -3.5f)
                arcTo(3f, 3f, 0f, false, true, 3f, 7f)
                verticalLineTo(5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(9f, 4.94f)
                arcTo(2f, 2f, 0f, false, false, 16f, 7f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3.94f)
                close()
                moveTo(5.5f, 5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, 1.5f, 1.93f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _Trophy20!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy20: ImageVector? = null

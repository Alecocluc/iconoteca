package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BreakoutRoom16: ImageVector
    get() {
        if (_BreakoutRoom16 != null) {
            return _BreakoutRoom16!!
        }
        _BreakoutRoom16 = ImageVector.Builder(
            name = "BreakoutRoom16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 9.5f)
                verticalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 14f)
                horizontalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 7f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(5f, -5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8.95f)
                curveToRelative(0.3f, -0.29f, 0.53f, -0.62f, 0.71f, -1f)
                horizontalLineToRelative(1.84f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(1.84f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1f, 0.71f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-7f, 6f)
                curveTo(3.67f, 8f, 3f, 8.67f, 3f, 9.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveTo(8f, 8.67f, 7.33f, 8f, 6.5f, 8f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _BreakoutRoom16!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom16: ImageVector? = null

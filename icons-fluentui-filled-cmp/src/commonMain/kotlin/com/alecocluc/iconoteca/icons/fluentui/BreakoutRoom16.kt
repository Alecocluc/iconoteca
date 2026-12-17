package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BreakoutRoom16: ImageVector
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
                arcTo(3.49f, 3.49f, 0f, false, false, 10f, 11.5f)
                verticalLineToRelative(-2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 6f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.98f, 0f, -1.86f, 0.4f, -2.5f, 1.05f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _BreakoutRoom16!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom16: ImageVector? = null

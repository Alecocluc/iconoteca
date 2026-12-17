package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BreakoutRoom32: ImageVector
    get() {
        if (_BreakoutRoom32 != null) {
            return _BreakoutRoom32!!
        }
        _BreakoutRoom32 = ImageVector.Builder(
            name = "BreakoutRoom32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(6.03f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 4.5f, -2.03f)
                horizontalLineToRelative(7f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.8f, -0.79f, 3.4f, -2.03f, 4.5f)
                horizontalLineToRelative(6.03f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(3f, 17.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 13f)
                horizontalLineToRelative(7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _BreakoutRoom32!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom32: ImageVector? = null

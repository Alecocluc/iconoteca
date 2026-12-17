package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BreakoutRoom32: ImageVector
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
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-6.03f)
                arcToRelative(6.02f, 6.02f, 0f, false, false, 1.49f, -2f)
                horizontalLineToRelative(4.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(4.54f)
                curveToRelative(-0.77f, 0.36f, -1.45f, 0.87f, -2f, 1.5f)
                verticalLineTo(7.5f)
                close()
                moveTo(7.5f, 13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 17.5f)
                verticalLineToRelative(7f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(7f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-7f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(5f, 17.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 15f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _BreakoutRoom32!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom32: ImageVector? = null

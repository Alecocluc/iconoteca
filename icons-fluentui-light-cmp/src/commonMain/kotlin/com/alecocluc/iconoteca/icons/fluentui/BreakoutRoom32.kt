package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.BreakoutRoom32: ImageVector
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
                curveToRelative(0.34f, -0.3f, 0.64f, -0.63f, 0.9f, -1f)
                horizontalLineToRelative(5.13f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(5.13f)
                curveToRelative(-0.37f, 0.26f, -0.7f, 0.56f, -1f, 0.9f)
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
                moveTo(4f, 17.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 24.5f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _BreakoutRoom32!!
    }

@Suppress("ObjectPropertyName")
private var _BreakoutRoom32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Link32: ImageVector
    get() {
        if (_Link32 != null) {
            return _Link32!!
        }
        _Link32 = ImageVector.Builder(
            name = "Link32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(-7f, 2.66f), end = Offset(4.83f, 37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 16.25f)
                curveTo(2f, 12.25f, 5.25f, 9f, 9.25f, 9f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, 0f, 9.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-4f, 0f, -7.25f, -3.25f, -7.25f, -7.25f)
                close()
                moveToRelative(28f, 0f)
                curveToRelative(0f, -4f, -3.25f, -7.25f, -7.25f, -7.25f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, 0f, 9.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.5f)
                curveToRelative(4f, 0f, 7.25f, -3.25f, 7.25f, -7.25f)
                close()
                moveTo(9.75f, 15f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(9.75f)
                close()
            }
        }.build()
        return _Link32!!
    }

@Suppress("ObjectPropertyName")
private var _Link32: ImageVector? = null

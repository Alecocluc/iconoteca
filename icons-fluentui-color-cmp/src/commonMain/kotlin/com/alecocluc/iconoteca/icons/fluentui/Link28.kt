package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Link28: ImageVector
    get() {
        if (_Link28 != null) {
            return _Link28!!
        }
        _Link28 = ImageVector.Builder(
            name = "Link28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(-5.71f, 2.75f), end = Offset(3.81f, 31.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -0.2f, 8f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, -0.22f, -12f)
                horizontalLineTo(11f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 0.22f, 12f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0.2f, -8f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20f)
                close()
                moveTo(8f, 13f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(20f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Link28!!
    }

@Suppress("ObjectPropertyName")
private var _Link28: ImageVector? = null

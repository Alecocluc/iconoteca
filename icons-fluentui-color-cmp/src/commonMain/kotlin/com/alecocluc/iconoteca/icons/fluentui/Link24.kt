package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Link24: ImageVector
    get() {
        if (_Link24 != null) {
            return _Link24!!
        }
        _Link24 = ImageVector.Builder(
            name = "Link24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 1f to Color(0xFF2764E7), start = Offset(-4.43f, 2.63f), end = Offset(3.5f, 26.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -0.18f, 6f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, -0.22f, -10f)
                horizontalLineTo(9f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 0.22f, 10f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, false, 0.18f, -6f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(17f)
                close()
                moveTo(7f, 11f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(17f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _Link24!!
    }

@Suppress("ObjectPropertyName")
private var _Link24: ImageVector? = null

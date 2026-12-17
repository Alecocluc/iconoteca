package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Clock32: ImageVector
    get() {
        if (_Clock32 != null) {
            return _Clock32!!
        }
        _Clock32 = ImageVector.Builder(
            name = "Clock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(6.67f, 0.44f), end = Offset(20.67f, 31.56f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 30f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, -28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 28f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFD1D1FF), start = Offset(14.61f, 9.53f), end = Offset(11.89f, 17.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Clock32!!
    }

@Suppress("ObjectPropertyName")
private var _Clock32: ImageVector? = null

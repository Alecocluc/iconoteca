package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AddCircle32: ImageVector
    get() {
        if (_AddCircle32 != null) {
            return _AddCircle32!!
        }
        _AddCircle32 = ImageVector.Builder(
            name = "AddCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(3f, 7.25f), end = Offset(22.32f, 27.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0xFFE3FFD9), start = Offset(11.63f, 10.43f), end = Offset(15.92f, 25.59f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _AddCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _AddCircle32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Person28: ImageVector
    get() {
        if (_Person28 != null) {
            return _Person28!!
        }
        _Person28 = ImageVector.Builder(
            name = "Person28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(8.76f, 17.33f), end = Offset(11.99f, 27.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(24f, 23.3f, 19.79f, 26f, 14f, 26f)
                reflectiveCurveTo(4f, 23.43f, 4f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(14f, 14.81f), end = Offset(18.52f, 31.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(24f, 23.3f, 19.79f, 26f, 14f, 26f)
                reflectiveCurveTo(4f, 23.43f, 4f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(10.85f, 3.6f), end = Offset(16.97f, 13.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
            }
        }.build()
        return _Person28!!
    }

@Suppress("ObjectPropertyName")
private var _Person28: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Book28: ImageVector
    get() {
        if (_Book28 != null) {
            return _Book28!!
        }
        _Book28 = ImageVector.Builder(
            name = "Book28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 0.72f to Color(0xFF58AAFE), start = Offset(13.65f, 24.4f), end = Offset(13.65f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 21.5f)
                horizontalLineToRelative(16.76f)
                reflectiveCurveToRelative(-0.26f, 0.81f, -0.26f, 2f)
                reflectiveCurveToRelative(0.26f, 2f, 0.26f, 2f)
                horizontalLineTo(8.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6f, 22.75f)
                verticalLineTo(21.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(11.21f, 6.49f), end = Offset(15.14f, 32.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.75f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8.75f, 26f)
                horizontalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.24f, -2f)
                horizontalLineTo(21.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineTo(8.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(12.29f, 4.64f), end = Offset(18.32f, 12.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.75f, 5.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _Book28!!
    }

@Suppress("ObjectPropertyName")
private var _Book28: ImageVector? = null

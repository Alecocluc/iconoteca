package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Edit32: ImageVector
    get() {
        if (_Edit32 != null) {
            return _Edit32!!
        }
        _Edit32 = ImageVector.Builder(
            name = "Edit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(17.29f, 11.42f), end = Offset(20.47f, 19.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.36f, 20.73f)
                lineTo(19.69f, 5.4f)
                lineToRelative(6.91f, 6.91f)
                lineToRelative(-15.33f, 15.33f)
                lineToRelative(-5.58f, -1.33f)
                lineToRelative(-1.33f, -5.58f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.26f to Color(0xFFFFD394), 1f to Color(0xFFFF921F), start = Offset(0.09f, 23.1f), end = Offset(7.47f, 30.33f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(4.36f, 20.73f)
                lineToRelative(0.5f, -0.5f)
                reflectiveCurveToRelative(0.27f, 2.4f, 2.4f, 4.52f)
                arcToRelative(8.39f, 8.39f, 0f, false, false, 4.5f, 2.4f)
                lineToRelative(-0.49f, 0.5f)
                curveToRelative(-0.5f, 0.5f, -1.14f, 0.85f, -1.84f, 1f)
                lineToRelative(-6.22f, 1.33f)
                arcToRelative(1f, 1f, 0f, false, true, -1.19f, -1.19f)
                lineToRelative(1.34f, -6.22f)
                curveToRelative(0.14f, -0.7f, 0.5f, -1.34f, 1f, -1.84f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFDD3CE2), start = Offset(27.45f, 4.49f), end = Offset(23.03f, 8.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21.65f, 3.43f)
                arcToRelative(4.89f, 4.89f, 0f, false, true, 6.91f, 6.92f)
                lineToRelative(-3.72f, 3.73f)
                lineToRelative(-6.92f, -6.92f)
                lineToRelative(3.73f, -3.73f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFFFE994), start = Offset(22.46f, 11.52f), end = Offset(15.56f, 8.59f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(24.32f, 14.6f)
                lineToRelative(2.83f, -2.84f)
                reflectiveCurveToRelative(-2.4f, -0.27f, -4.52f, -2.4f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, -2.4f, -4.51f)
                lineToRelative(-2.82f, 2.83f)
                reflectiveCurveToRelative(0.27f, 2.4f, 2.4f, 4.52f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, 4.51f, 2.4f)
                close()
            }
        }.build()
        return _Edit32!!
    }

@Suppress("ObjectPropertyName")
private var _Edit32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Edit20: ImageVector
    get() {
        if (_Edit20 != null) {
            return _Edit20!!
        }
        _Edit20 = ImageVector.Builder(
            name = "Edit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(10.89f, 7.02f), end = Offset(12.79f, 12.24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.25f, 3.54f)
                lineTo(4f, 11.8f)
                lineToRelative(1.05f, 3.16f)
                lineToRelative(3.17f, 1.03f)
                lineToRelative(8.24f, -8.23f)
                lineToRelative(-4.2f, -4.2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.26f to Color(0xFFFFD394), 1f to Color(0xFFFF921F), start = Offset(1.09f, 13.44f), end = Offset(5.65f, 17.97f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(4.12f, 11.67f)
                lineToRelative(-0.57f, 0.58f)
                curveToRelative(-0.33f, 0.33f, -0.56f, 0.74f, -0.66f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.87f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.34f, 1.24f, -0.68f)
                lineToRelative(0.56f, -0.56f)
                reflectiveCurveToRelative(-1.6f, -0.48f, -2.67f, -1.54f)
                arcToRelative(7.23f, 7.23f, 0f, false, true, -1.54f, -2.67f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFDD3CE2), start = Offset(16.5f, 3.49f), end = Offset(13.86f, 5.97f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineToRelative(-2.08f, 2.08f)
                lineToRelative(-4.2f, -4.2f)
                lineToRelative(2.08f, -2.09f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFFFE994), start = Offset(13.28f, 7.88f), end = Offset(9.16f, 6.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.26f, 5.53f)
                lineTo(11.9f, 3.9f)
                reflectiveCurveToRelative(0.47f, 1.6f, 1.54f, 2.67f)
                arcTo(7.2f, 7.2f, 0f, false, false, 16.1f, 8.1f)
                lineTo(14.5f, 9.72f)
                reflectiveCurveToRelative(-1.62f, -0.47f, -2.68f, -1.53f)
                arcToRelative(7.28f, 7.28f, 0f, false, true, -1.55f, -2.66f)
                close()
            }
        }.build()
        return _Edit20!!
    }

@Suppress("ObjectPropertyName")
private var _Edit20: ImageVector? = null

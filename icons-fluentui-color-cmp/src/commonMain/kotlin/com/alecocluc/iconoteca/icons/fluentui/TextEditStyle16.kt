package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.TextEditStyle16: ImageVector
    get() {
        if (_TextEditStyle16 != null) {
            return _TextEditStyle16!!
        }
        _TextEditStyle16 = ImageVector.Builder(
            name = "TextEditStyle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 0.68f to Color(0xFF0078D4), 0.84f to Color(0xFF0057AA), 1f to Color(0xFF0057AA), start = Offset(2f, 2.47f), end = Offset(4.32f, 11.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 2f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(2.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.34f)
                lineTo(5f, 4f)
                lineTo(2.97f, 9.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.34f)
                lineToRelative(2.5f, -7f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 2f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 0.68f to Color(0xFF0078D4), 0.84f to Color(0xFF0057AA), 1f to Color(0xFF0057AA), start = Offset(2f, 2.47f), end = Offset(4.32f, 11.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(10.06f, 7.72f), end = Offset(11.18f, 10.79f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(8.73f, 12.97f)
                lineToRelative(4.6f, -4.6f)
                lineToRelative(-2.7f, -2.7f)
                lineToRelative(-4.6f, 4.6f)
                lineTo(6f, 12.99f)
                lineToRelative(2.72f, -0.02f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.26f to Color(0xFFFFD394), 1f to Color(0xFFFF921F), start = Offset(3.91f, 11.41f), end = Offset(6.98f, 14.46f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 13.6f)
                curveToRelative(0.49f, -0.09f, 0.93f, -0.33f, 1.28f, -0.67f)
                curveToRelative(0f, 0f, -0.91f, -0.21f, -1.7f, -1f)
                curveToRelative(-0.8f, -0.8f, -1f, -1.71f, -1f, -1.71f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.8f, -0.69f, 1.28f)
                lineToRelative(-0.38f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.59f, 0.59f)
                lineToRelative(1.9f, -0.38f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFDD3CE2), start = Offset(13.23f, 5.77f), end = Offset(11.87f, 7.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.44f, 5.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineTo(9.6f, 6.68f)
                lineToRelative(2.7f, 2.71f)
                lineToRelative(1.13f, -1.12f)
                curveToRelative(0.75f, -0.75f, 0.75f, -1.96f, 0f, -2.7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFFFE994), start = Offset(11.24f, 8.48f), end = Offset(8.7f, 7.37f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12.1f, 9.62f)
                lineToRelative(0.88f, -0.89f)
                reflectiveCurveToRelative(-0.92f, -0.2f, -1.71f, -1f)
                curveToRelative(-0.8f, -0.8f, -1f, -1.7f, -1f, -1.7f)
                lineToRelative(-0.89f, 0.88f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 2.71f, 2.7f)
                close()
            }
        }.build()
        return _TextEditStyle16!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyle16: ImageVector? = null

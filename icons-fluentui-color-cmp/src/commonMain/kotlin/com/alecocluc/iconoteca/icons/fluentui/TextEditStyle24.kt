package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.TextEditStyle24: ImageVector
    get() {
        if (_TextEditStyle24 != null) {
            return _TextEditStyle24!!
        }
        _TextEditStyle24 = ImageVector.Builder(
            name = "TextEditStyle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 0.68f to Color(0xFF0078D4), 0.84f to Color(0xFF0057AA), 1f to Color(0xFF0057AA), start = Offset(3f, 2.65f), end = Offset(5.96f, 14.68f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(8.2f, 2.47f)
                lineToRelative(-0.05f, -0.1f)
                arcTo(0.74f, 0.74f, 0f, false, false, 7.41f, 2f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.56f, 0.36f)
                lineToRelative(-0.05f, 0.1f)
                lineToRelative(-3.25f, 8.25f)
                lineToRelative(-0.5f, 1.25f)
                lineToRelative(-0.03f, 0.1f)
                curveToRelative(-0.09f, 0.35f, 0.1f, 0.73f, 0.45f, 0.87f)
                lineToRelative(0.1f, 0.03f)
                curveToRelative(0.36f, 0.1f, 0.74f, -0.1f, 0.88f, -0.45f)
                lineToRelative(0.25f, -0.64f)
                lineToRelative(0.74f, -1.88f)
                horizontalLineToRelative(4.12f)
                lineToRelative(0.74f, 1.88f)
                lineToRelative(0.25f, 0.64f)
                curveToRelative(0.14f, 0.35f, 0.52f, 0.54f, 0.88f, 0.45f)
                lineToRelative(0.1f, -0.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.45f, -0.87f)
                lineToRelative(-0.03f, -0.1f)
                lineToRelative(-0.5f, -1.25f)
                lineTo(8.2f, 2.47f)
                close()
                moveToRelative(0.76f, 6.03f)
                lineTo(7.5f, 4.8f)
                lineTo(6.04f, 8.5f)
                horizontalLineToRelative(2.92f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFA43D), 1f to Color(0xFFFB5937), start = Offset(14.55f, 11.68f), end = Offset(15.97f, 17.24f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(12.95f, 20.1f)
                lineToRelative(7.11f, -7.1f)
                lineToRelative(-4.55f, -4.56f)
                lineToRelative(-7.12f, 7.11f)
                lineToRelative(0.15f, 4.4f)
                lineToRelative(4.4f, 0.15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.26f to Color(0xFFFFD394), 1f to Color(0xFFFF921F), start = Offset(5.46f, 17.35f), end = Offset(10.11f, 22.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.95f, 20.1f)
                curveToRelative(-0.27f, 0.27f, -0.61f, 0.47f, -0.98f, 0.57f)
                lineToRelative(-4.61f, 1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.94f)
                lineToRelative(1.38f, -4.54f)
                curveToRelative(0.11f, -0.35f, 0.3f, -0.67f, 0.57f, -0.94f)
                curveToRelative(0f, 0f, 0.28f, 1.7f, 1.57f, 2.98f)
                arcToRelative(6.06f, 6.06f, 0f, false, false, 2.99f, 1.57f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF97DBD), 1f to Color(0xFFDD3CE2), start = Offset(19.4f, 9.09f), end = Offset(16.58f, 11.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.06f, 13f)
                arcToRelative(3.22f, 3.22f, 0f, true, false, -4.55f, -4.56f)
                lineToRelative(-2.17f, 2.16f)
                lineToRelative(4.56f, 4.55f)
                lineTo(20.06f, 13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFFFE994), start = Offset(16.11f, 13.74f), end = Offset(11.36f, 11.66f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(17.19f, 15.85f)
                lineToRelative(2.16f, -2.15f)
                reflectiveCurveToRelative(-1.7f, -0.28f, -2.98f, -1.57f)
                curveToRelative(-1.28f, -1.28f, -1.57f, -2.98f, -1.57f, -2.98f)
                lineToRelative(-2.17f, 2.16f)
                reflectiveCurveToRelative(0.28f, 1.7f, 1.57f, 2.98f)
                arcToRelative(6.06f, 6.06f, 0f, false, false, 2.99f, 1.56f)
                close()
            }
        }.build()
        return _TextEditStyle24!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyle24: ImageVector? = null

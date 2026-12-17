package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Pin48: ImageVector
    get() {
        if (_Pin48 != null) {
            return _Pin48!!
        }
        _Pin48 = ImageVector.Builder(
            name = "Pin48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.45f to Color(0xFF7B7BFF), 1f to Color(0xFF102784), start = Offset(9.22f, 38.78f), end = Offset(19.55f, 30.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.88f, 30.88f)
                lineTo(8.13f, 41.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(10.75f, -10.75f)
                lineToRelative(1.76f, 1.76f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFD9D9D9)),
            ) {
                moveToRelative(31.82f, 5.55f)
                lineToRelative(10.63f, 10.63f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -1.23f, 7.61f)
                lineToRelative(-10.55f, 5.27f)
                curveToRelative(-0.3f, 0.15f, -0.51f, 0.4f, -0.62f, 0.71f)
                lineToRelative(-2.69f, 7.77f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.54f, 1.05f)
                lineTo(9.42f, 25.18f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.04f, -4.54f)
                lineToRelative(7.77f, -2.69f)
                curveToRelative(0.3f, -0.1f, 0.56f, -0.33f, 0.7f, -0.62f)
                lineToRelative(5.28f, -10.55f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 7.6f, -1.23f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(9.86f, 10.76f), end = Offset(34.18f, 36.03f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(31.82f, 5.55f)
                lineToRelative(10.63f, 10.63f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -1.23f, 7.61f)
                lineToRelative(-10.55f, 5.27f)
                curveToRelative(-0.3f, 0.15f, -0.51f, 0.4f, -0.62f, 0.71f)
                lineToRelative(-2.69f, 7.77f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.54f, 1.05f)
                lineTo(9.42f, 25.18f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.04f, -4.54f)
                lineToRelative(7.77f, -2.69f)
                curveToRelative(0.3f, -0.1f, 0.56f, -0.33f, 0.7f, -0.62f)
                lineToRelative(5.28f, -10.55f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 7.6f, -1.23f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFE362F8), 1f to Color(0x009966FF), center = Offset(35.82f, 32.44f), radius = 15.6635f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveToRelative(31.82f, 5.55f)
                lineToRelative(10.63f, 10.63f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -1.23f, 7.61f)
                lineToRelative(-10.55f, 5.27f)
                curveToRelative(-0.3f, 0.15f, -0.51f, 0.4f, -0.62f, 0.71f)
                lineToRelative(-2.69f, 7.77f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.54f, 1.05f)
                lineTo(9.42f, 25.18f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.04f, -4.54f)
                lineToRelative(7.77f, -2.69f)
                curveToRelative(0.3f, -0.1f, 0.56f, -0.33f, 0.7f, -0.62f)
                lineToRelative(5.28f, -10.55f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 7.6f, -1.23f)
                close()
            }
        }.build()
        return _Pin48!!
    }

@Suppress("ObjectPropertyName")
private var _Pin48: ImageVector? = null

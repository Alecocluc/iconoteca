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

public val FluentIcons.Color.Pin32: ImageVector
    get() {
        if (_Pin32 != null) {
            return _Pin32!!
        }
        _Pin32 = ImageVector.Builder(
            name = "Pin32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.45f to Color(0xFF7B7BFF), 1f to Color(0xFF102784), start = Offset(6.25f, 25.75f), end = Offset(12.95f, 20.62f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.7f, 19.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(7f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFD9D9D9)),
            ) {
                moveTo(15.74f, 4.28f)
                arcToRelative(4f, 4f, 0f, false, true, 6.41f, -1.04f)
                lineToRelative(6.61f, 6.61f)
                arcToRelative(4f, 4f, 0f, false, true, -1.04f, 6.4f)
                lineToRelative(-6.35f, 3.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.75f, 0.87f)
                lineToRelative(-1.66f, 4.98f)
                arcToRelative(2f, 2f, 0f, false, true, -3.31f, 0.78f)
                lineToRelative(-9.71f, -9.7f)
                arcToRelative(2f, 2f, 0f, false, true, 0.78f, -3.32f)
                lineToRelative(4.98f, -1.66f)
                curveToRelative(0.38f, -0.13f, 0.7f, -0.4f, 0.87f, -0.75f)
                lineToRelative(3.17f, -6.35f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(6.23f, 6.67f), end = Offset(23.2f, 24.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.74f, 4.28f)
                arcToRelative(4f, 4f, 0f, false, true, 6.41f, -1.04f)
                lineToRelative(6.61f, 6.61f)
                arcToRelative(4f, 4f, 0f, false, true, -1.04f, 6.4f)
                lineToRelative(-6.35f, 3.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.75f, 0.87f)
                lineToRelative(-1.66f, 4.98f)
                arcToRelative(2f, 2f, 0f, false, true, -3.31f, 0.78f)
                lineToRelative(-9.71f, -9.7f)
                arcToRelative(2f, 2f, 0f, false, true, 0.78f, -3.32f)
                lineToRelative(4.98f, -1.66f)
                curveToRelative(0.38f, -0.13f, 0.7f, -0.4f, 0.87f, -0.75f)
                lineToRelative(3.17f, -6.35f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFE362F8), 1f to Color(0x009966FF), center = Offset(24.34f, 21.8f), radius = 10.9288f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(15.74f, 4.28f)
                arcToRelative(4f, 4f, 0f, false, true, 6.41f, -1.04f)
                lineToRelative(6.61f, 6.61f)
                arcToRelative(4f, 4f, 0f, false, true, -1.04f, 6.4f)
                lineToRelative(-6.35f, 3.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.75f, 0.87f)
                lineToRelative(-1.66f, 4.98f)
                arcToRelative(2f, 2f, 0f, false, true, -3.31f, 0.78f)
                lineToRelative(-9.71f, -9.7f)
                arcToRelative(2f, 2f, 0f, false, true, 0.78f, -3.32f)
                lineToRelative(4.98f, -1.66f)
                curveToRelative(0.38f, -0.13f, 0.7f, -0.4f, 0.87f, -0.75f)
                lineToRelative(3.17f, -6.35f)
                close()
            }
        }.build()
        return _Pin32!!
    }

@Suppress("ObjectPropertyName")
private var _Pin32: ImageVector? = null

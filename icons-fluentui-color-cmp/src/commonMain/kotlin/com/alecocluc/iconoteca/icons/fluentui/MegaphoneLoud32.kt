package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.MegaphoneLoud32: ImageVector
    get() {
        if (_MegaphoneLoud32 != null) {
            return _MegaphoneLoud32!!
        }
        _MegaphoneLoud32 = ImageVector.Builder(
            name = "MegaphoneLoud32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF0C74A1), start = Offset(24.36f, 37.07f), end = Offset(19.62f, 25.44f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 24.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveToRelative(5.5f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.08f to Color(0xFFE362F8), 0.66f to Color(0x009966FF), start = Offset(14.14f, 20.57f), end = Offset(18.86f, 32.36f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(11f, 24.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveToRelative(5.5f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(3.89f, 8.69f), end = Offset(21.15f, 26.61f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27.12f, 15.24f)
                arcToRelative(3f, 3f, 0f, false, true, -0.78f, 4.8f)
                lineTo(9.06f, 28.68f)
                arcToRelative(3f, 3f, 0f, false, true, -3.46f, -0.56f)
                lineTo(3.88f, 26.4f)
                arcToRelative(3f, 3f, 0f, false, true, -0.56f, -3.46f)
                lineToRelative(8.64f, -17.28f)
                arcToRelative(3f, 3f, 0f, false, true, 4.8f, -0.78f)
                lineToRelative(10.36f, 10.36f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x009966FF), 0.63f to Color(0xFFE362F8), start = Offset(15.5f, 18.06f), end = Offset(26.44f, 36.03f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(27.12f, 15.24f)
                arcToRelative(3f, 3f, 0f, false, true, -0.78f, 4.8f)
                lineTo(9.06f, 28.68f)
                arcToRelative(3f, 3f, 0f, false, true, -3.46f, -0.56f)
                lineTo(3.88f, 26.4f)
                arcToRelative(3f, 3f, 0f, false, true, -0.56f, -3.46f)
                lineToRelative(8.64f, -17.28f)
                arcToRelative(3f, 3f, 0f, false, true, 4.8f, -0.78f)
                lineToRelative(10.36f, 10.36f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.62f to Color(0xFFFB5937), 0.94f to Color(0xFFFFA43D), center = Offset(8.58f, 23.28f), radius = 33.2915f, tileMode = TileMode.Clamp),
            ) {
                moveTo(20.72f, 5.99f)
                arcToRelative(1f, 1f, 0f, false, true, -0.68f, -1.24f)
                lineToRelative(0.83f, -2.88f)
                arcToRelative(1f, 1f, 0f, false, true, 1.92f, 0.55f)
                lineToRelative(-0.83f, 2.88f)
                arcToRelative(1f, 1f, 0f, false, true, -1.24f, 0.69f)
                close()
                moveToRelative(7.99f, -2.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.42f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
                moveTo(27f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _MegaphoneLoud32!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud32: ImageVector? = null

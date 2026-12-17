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

public val FluentIcons.Color.Pin28: ImageVector
    get() {
        if (_Pin28 != null) {
            return _Pin28!!
        }
        _Pin28 = ImageVector.Builder(
            name = "Pin28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.45f to Color(0xFF7B7BFF), 1f to Color(0xFF102784), start = Offset(4.88f, 23.12f), end = Offset(11.69f, 17.91f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(10.53f, 18.53f)
                lineToRelative(-6.25f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(6.25f, -6.25f)
                lineToRelative(1.06f, 1.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFD9D9D9)),
            ) {
                moveTo(19.04f, 3.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.24f, 0.9f)
                lineToRelative(-2.55f, 5.4f)
                curveToRelative(-0.2f, 0.4f, -0.53f, 0.72f, -0.95f, 0.88f)
                lineToRelative(-4.13f, 1.59f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.61f, 2.87f)
                lineToRelative(7.32f, 7.32f)
                curveToRelative(0.9f, 0.9f, 2.42f, 0.57f, 2.87f, -0.6f)
                lineToRelative(1.6f, -4.14f)
                curveToRelative(0.15f, -0.42f, 0.47f, -0.76f, 0.87f, -0.95f)
                lineToRelative(5.4f, -2.55f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.9f, -5.24f)
                lineToRelative(-5.48f, -5.48f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF1384B1), start = Offset(5.77f, 6.36f), end = Offset(19.87f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19.04f, 3.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.24f, 0.9f)
                lineToRelative(-2.55f, 5.4f)
                curveToRelative(-0.2f, 0.4f, -0.53f, 0.72f, -0.95f, 0.88f)
                lineToRelative(-4.13f, 1.59f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.61f, 2.87f)
                lineToRelative(7.32f, 7.32f)
                curveToRelative(0.9f, 0.9f, 2.42f, 0.57f, 2.87f, -0.6f)
                lineToRelative(1.6f, -4.14f)
                curveToRelative(0.15f, -0.42f, 0.47f, -0.76f, 0.87f, -0.95f)
                lineToRelative(5.4f, -2.55f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.9f, -5.24f)
                lineToRelative(-5.48f, -5.48f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFE362F8), 1f to Color(0x009966FF), center = Offset(20.8242f, 18.9229f), radius = 9.0814f, tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(19.04f, 3.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.24f, 0.9f)
                lineToRelative(-2.55f, 5.4f)
                curveToRelative(-0.2f, 0.4f, -0.53f, 0.72f, -0.95f, 0.88f)
                lineToRelative(-4.13f, 1.59f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.61f, 2.87f)
                lineToRelative(7.32f, 7.32f)
                curveToRelative(0.9f, 0.9f, 2.42f, 0.57f, 2.87f, -0.6f)
                lineToRelative(1.6f, -4.14f)
                curveToRelative(0.15f, -0.42f, 0.47f, -0.76f, 0.87f, -0.95f)
                lineToRelative(5.4f, -2.55f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.9f, -5.24f)
                lineToRelative(-5.48f, -5.48f)
                close()
            }
        }.build()
        return _Pin28!!
    }

@Suppress("ObjectPropertyName")
private var _Pin28: ImageVector? = null

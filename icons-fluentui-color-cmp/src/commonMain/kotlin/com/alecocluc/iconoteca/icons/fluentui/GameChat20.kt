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

public val FluentIcons.Color.GameChat20: ImageVector
    get() {
        if (_GameChat20 != null) {
            return _GameChat20!!
        }
        _GameChat20 = ImageVector.Builder(
            name = "GameChat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(2.43f, 3.25f), end = Offset(12.9f, 21.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, -5.27f, 8.87f)
                lineToRelative(-0.71f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, 0.6f)
                lineTo(5f, 12.2f)
                arcTo(6f, 6f, 0f, true, false, 8f, 1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.18f to Color(0xFF1B44B1), 0.93f to Color(0x001B44B1), center = Offset(10.03f, 14.34f), radius = 6.277f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, -5.27f, 8.87f)
                lineToRelative(-0.71f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, 0.6f)
                lineTo(5f, 12.2f)
                arcTo(6f, 6f, 0f, true, false, 8f, 1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(6.35f, 5.55f), end = Offset(6.73f, 8.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(6.35f, 5.55f), end = Offset(6.73f, 8.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 8f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFB5BBCE), 0.38f to Color(0xFFA0A7BE), 1f to Color(0xFF728192), start = Offset(8.13f, 11.38f), end = Offset(12.43f, 19.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.93f, 10.21f)
                curveToRelative(0.3f, -0.18f, 0.67f, -0.25f, 1.02f, -0.19f)
                lineToRelative(0.77f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.47f, 1.12f)
                lineToRelative(1.2f, 2.52f)
                curveToRelative(0.56f, 1.2f, 0.69f, 2.19f, 0.57f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.82f, 1.8f)
                curveToRelative(-0.27f, 0.32f, -0.65f, 0.45f, -1.01f, 0.4f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -0.9f, -0.49f)
                lineToRelative(-0.82f, -0.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.15f, -0.53f)
                horizontalLineToRelative(-3.52f)
                curveToRelative(-0.44f, 0f, -0.86f, 0.2f, -1.15f, 0.53f)
                lineToRelative(-0.82f, 0.97f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -0.9f, 0.5f)
                curveToRelative(-0.36f, 0.04f, -0.74f, -0.09f, -1f, -0.4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.83f, -1.8f)
                curveToRelative(-0.12f, -0.82f, 0f, -1.82f, 0.57f, -3f)
                lineToRelative(1.2f, -2.53f)
                arcToRelative(2f, 2f, 0f, false, true, 1.47f, -1.12f)
                lineToRelative(0.77f, -0.13f)
                curveToRelative(0.35f, -0.06f, 0.72f, 0f, 1.02f, 0.2f)
                lineToRelative(0.13f, 0.07f)
                curveToRelative(0.23f, 0.14f, 0.5f, 0.21f, 0.77f, 0.21f)
                horizontalLineToRelative(1.06f)
                curveToRelative(0.27f, 0f, 0.54f, -0.07f, 0.77f, -0.21f)
                lineToRelative(0.13f, -0.08f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF3E3E3E)),
            ) {
                moveTo(13.25f, 13.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _GameChat20!!
    }

@Suppress("ObjectPropertyName")
private var _GameChat20: ImageVector? = null

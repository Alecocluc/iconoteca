package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Globe20: ImageVector
    get() {
        if (_Globe20 != null) {
            return _Globe20!!
        }
        _Globe20 = ImageVector.Builder(
            name = "Globe20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF2052CB), start = Offset(5.56f, 4.67f), end = Offset(17.11f, 15.33f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0f to Color(0xFF25A2F0), 0.97f to Color(0xFF3BD5FF), center = Offset(14.9962f, 14.0116f), radius = 12.7313f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.85f, 2.3f)
                curveToRelative(-0.3f, 0.42f, -0.58f, 0.93f, -0.81f, 1.5f)
                curveToRelative(-0.37f, 0.9f, -0.65f, 2f, -0.83f, 3.2f)
                horizontalLineTo(2.58f)
                curveToRelative(-0.13f, 0.32f, -0.24f, 0.66f, -0.33f, 1f)
                horizontalLineTo(6.1f)
                arcToRelative(21.55f, 21.55f, 0f, false, false, 0f, 4f)
                horizontalLineTo(2.25f)
                curveToRelative(0.09f, 0.34f, 0.2f, 0.68f, 0.33f, 1f)
                horizontalLineToRelative(3.63f)
                curveToRelative(0.18f, 1.2f, 0.46f, 2.3f, 0.83f, 3.2f)
                curveToRelative(0.23f, 0.57f, 0.5f, 1.08f, 0.81f, 1.5f)
                arcToRelative(8f, 8f, 0f, false, false, 4.3f, 0f)
                curveToRelative(0.3f, -0.42f, 0.58f, -0.93f, 0.81f, -1.5f)
                curveToRelative(0.37f, -0.9f, 0.65f, -2f, 0.83f, -3.2f)
                horizontalLineToRelative(3.63f)
                curveToRelative(0.13f, -0.32f, 0.24f, -0.66f, 0.33f, -1f)
                horizontalLineTo(13.9f)
                arcToRelative(21.54f, 21.54f, 0f, false, false, 0f, -4f)
                horizontalLineToRelative(3.84f)
                curveToRelative(-0.09f, -0.34f, -0.2f, -0.68f, -0.33f, -1f)
                horizontalLineToRelative(-3.63f)
                curveToRelative(-0.18f, -1.2f, -0.46f, -2.3f, -0.83f, -3.2f)
                arcToRelative(7.06f, 7.06f, 0f, false, false, -0.81f, -1.5f)
                arcToRelative(8f, 8f, 0f, false, false, -4.3f, 0f)
                close()
                moveTo(7.22f, 7f)
                curveToRelative(0.17f, -1.08f, 0.42f, -2.04f, 0.74f, -2.82f)
                curveToRelative(0.3f, -0.73f, 0.65f, -1.3f, 1f, -1.66f)
                curveTo(9.33f, 2.15f, 9.68f, 2f, 10f, 2f)
                curveToRelative(0.33f, 0f, 0.68f, 0.15f, 1.03f, 0.52f)
                curveToRelative(0.36f, 0.37f, 0.7f, 0.93f, 1f, 1.66f)
                curveToRelative(0.33f, 0.78f, 0.58f, 1.74f, 0.75f, 2.82f)
                horizontalLineTo(7.22f)
                close()
                moveTo(10f, 18f)
                curveToRelative(0.33f, 0f, 0.68f, -0.15f, 1.03f, -0.52f)
                curveToRelative(0.36f, -0.37f, 0.7f, -0.93f, 1f, -1.66f)
                curveToRelative(0.33f, -0.78f, 0.58f, -1.74f, 0.75f, -2.82f)
                horizontalLineTo(7.22f)
                curveToRelative(0.17f, 1.08f, 0.42f, 2.04f, 0.74f, 2.82f)
                curveToRelative(0.3f, 0.73f, 0.65f, 1.3f, 1f, 1.66f)
                curveToRelative(0.36f, 0.37f, 0.71f, 0.52f, 1.04f, 0.52f)
                close()
                moveToRelative(-3f, -8f)
                curveToRelative(0f, 0.7f, 0.03f, 1.36f, 0.1f, 2f)
                horizontalLineToRelative(5.8f)
                arcToRelative(20.47f, 20.47f, 0f, false, false, 0f, -4f)
                horizontalLineTo(7.1f)
                curveToRelative(-0.07f, 0.64f, -0.1f, 1.3f, -0.1f, 2f)
                close()
            }
        }.build()
        return _Globe20!!
    }

@Suppress("ObjectPropertyName")
private var _Globe20: ImageVector? = null

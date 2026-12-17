package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cake: ImageVector
    get() {
        if (_Cake != null) {
            return _Cake!!
        }
        _Cake = ImageVector.Builder(
            name = "Cake",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 112f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(134f)
                verticalLineTo(77.4f)
                arcTo(30.05f, 30.05f, 0f, false, false, 158f, 48f)
                curveToRelative(0f, -26.9f, -25.58f, -44.27f, -26.67f, -45f)
                arcToRelative(6f, 6f, 0f, false, false, -6.66f, 0f)
                curveTo(123.58f, 3.73f, 98f, 21.1f, 98f, 48f)
                arcToRelative(30.05f, 30.05f, 0f, false, false, 24f, 29.4f)
                verticalLineTo(90f)
                horizontalLineTo(48f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(23.33f)
                arcToRelative(38.81f, 38.81f, 0f, false, false, 8f, 23.57f)
                verticalLineTo(200f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(200f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(158.9f)
                arcToRelative(38.81f, 38.81f, 0f, false, false, 8f, -23.57f)
                close()
                moveTo(110f, 48f)
                curveToRelative(0f, -15.4f, 12f, -27.41f, 18f, -32.44f)
                curveToRelative(6f, 5f, 18f, 17f, 18f, 32.44f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                close()
                moveTo(38f, 112f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineTo(208f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(23.33f)
                curveToRelative(0f, 14.32f, -11.33f, 26.28f, -25.26f, 26.66f)
                arcTo(26f, 26f, 0f, false, true, 166f, 136f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(26f, 26f, 0f, false, true, -52f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(26f, 26f, 0f, false, true, -26.74f, 26f)
                curveTo(49.33f, 161.61f, 38f, 149.65f, 38f, 135.33f)
                close()
                moveToRelative(162f, 98f)
                horizontalLineTo(56f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(169.31f)
                arcTo(36.8f, 36.8f, 0f, false, false, 62.94f, 174f)
                arcTo(37.82f, 37.82f, 0f, false, false, 90.5f, 163.24f)
                arcTo(38.83f, 38.83f, 0f, false, false, 96f, 156.5f)
                arcToRelative(38f, 38f, 0f, false, false, 64f, 0f)
                arcToRelative(38.83f, 38.83f, 0f, false, false, 5.52f, 6.74f)
                arcTo(37.73f, 37.73f, 0f, false, false, 192f, 174f)
                horizontalLineToRelative(1.07f)
                arcTo(36.8f, 36.8f, 0f, false, false, 210f, 169.31f)
                verticalLineTo(200f)
                arcTo(10f, 10f, 0f, false, true, 200f, 210f)
                close()
            }
        }.build()
        return _Cake!!
    }

@Suppress("ObjectPropertyName")
private var _Cake: ImageVector? = null

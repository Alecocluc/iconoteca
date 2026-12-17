package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Popcorn: ImageVector
    get() {
        if (_Popcorn != null) {
            return _Popcorn!!
        }
        _Popcorn = ImageVector.Builder(
            name = "Popcorn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.14f, 75.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.79f, -1.43f)
                lineToRelative(-1.41f, 0.4f)
                arcToRelative(42f, 42f, 0f, false, false, -54.07f, -30.52f)
                arcToRelative(42f, 42f, 0f, false, false, -77.74f, 0f)
                arcTo(42f, 42f, 0f, false, false, 35.06f, 74.63f)
                lineToRelative(-1.41f, -0.4f)
                arcToRelative(6f, 6f, 0f, false, false, -7.49f, 7.14f)
                lineTo(56.71f, 211.21f)
                arcTo(14f, 14f, 0f, false, false, 70.34f, 222f)
                horizontalLineTo(185.66f)
                arcToRelative(14f, 14f, 0f, false, false, 13.63f, -10.79f)
                lineTo(229.84f, 81.37f)
                arcTo(6f, 6f, 0f, false, false, 228.14f, 75.66f)
                close()
                moveTo(76f, 54f)
                arcToRelative(29.54f, 29.54f, 0f, false, true, 14f, 3.49f)
                arcToRelative(6f, 6f, 0f, false, false, 8.68f, -4f)
                arcToRelative(30f, 30f, 0f, false, true, 58.56f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 8.67f, 4f)
                arcTo(29.6f, 29.6f, 0f, false, true, 180f, 54f)
                arcToRelative(30f, 30f, 0f, false, true, 29.39f, 23.94f)
                lineTo(168.32f, 89.67f)
                lineToRelative(-35.12f, -14f)
                arcToRelative(14f, 14f, 0f, false, false, -10.4f, 0f)
                lineToRelative(-35.12f, 14f)
                lineTo(46.61f, 77.94f)
                arcTo(30f, 30f, 0f, false, true, 76f, 54f)
                close()
                moveToRelative(85.44f, 45.84f)
                lineTo(146.75f, 210f)
                horizontalLineToRelative(-37.5f)
                lineTo(94.56f, 99.84f)
                lineToRelative(32.7f, -13.08f)
                arcToRelative(2f, 2f, 0f, false, true, 1.48f, 0f)
                close()
                moveToRelative(-93f, 108.62f)
                lineTo(40.18f, 88.58f)
                lineToRelative(42.39f, 12.11f)
                lineTo(97.15f, 210f)
                horizontalLineTo(70.34f)
                arcTo(2f, 2f, 0f, false, true, 68.39f, 208.46f)
                close()
                moveToRelative(119.22f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 1.54f)
                horizontalLineTo(158.85f)
                lineToRelative(14.58f, -109.31f)
                lineToRelative(42.39f, -12.11f)
                close()
            }
        }.build()
        return _Popcorn!!
    }

@Suppress("ObjectPropertyName")
private var _Popcorn: ImageVector? = null

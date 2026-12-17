package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Popcorn: ImageVector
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
                moveTo(226.76f, 77.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.86f, -1f)
                lineToRelative(-3.49f, 1f)
                arcTo(40f, 40f, 0f, false, false, 165.7f, 46.64f)
                arcToRelative(40f, 40f, 0f, false, false, -75.4f, 0f)
                arcTo(40f, 40f, 0f, false, false, 36.59f, 77.15f)
                lineToRelative(-3.49f, -1f)
                arcToRelative(4f, 4f, 0f, false, false, -5f, 4.77f)
                lineTo(58.66f, 210.75f)
                arcTo(11.94f, 11.94f, 0f, false, false, 70.34f, 220f)
                horizontalLineTo(185.66f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 11.68f, -9.25f)
                lineTo(227.89f, 80.92f)
                arcTo(4f, 4f, 0f, false, false, 226.76f, 77.11f)
                close()
                moveTo(76f, 52f)
                arcToRelative(32.08f, 32.08f, 0f, false, true, 15f, 3.72f)
                arcToRelative(4f, 4f, 0f, false, false, 5.78f, -2.66f)
                arcToRelative(32f, 32f, 0f, false, true, 62.47f, 0f)
                arcTo(4f, 4f, 0f, false, false, 165f, 55.72f)
                arcToRelative(32f, 32f, 0f, false, true, 46.65f, 23.64f)
                lineTo(168.22f, 91.78f)
                lineTo(132.46f, 77.47f)
                arcToRelative(12f, 12f, 0f, false, false, -8.92f, 0f)
                lineTo(87.78f, 91.78f)
                lineTo(44.33f, 79.36f)
                arcTo(32f, 32f, 0f, false, true, 76f, 52f)
                close()
                moveTo(70.34f, 212f)
                arcToRelative(4f, 4f, 0f, false, true, -3.9f, -3.08f)
                lineToRelative(-29f, -123.2f)
                lineTo(84.38f, 99.13f)
                lineTo(99.43f, 212f)
                close()
                moveToRelative(37.16f, 0f)
                lineTo(92.38f, 98.56f)
                lineTo(126.52f, 84.9f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, 0f)
                lineToRelative(34.13f, 13.66f)
                lineTo(148.5f, 212f)
                close()
                moveToRelative(82.06f, -3.08f)
                arcToRelative(4f, 4f, 0f, false, true, -3.9f, 3.08f)
                horizontalLineTo(156.57f)
                lineTo(171.62f, 99.13f)
                lineToRelative(46.92f, -13.41f)
                close()
            }
        }.build()
        return _Popcorn!!
    }

@Suppress("ObjectPropertyName")
private var _Popcorn: ImageVector? = null

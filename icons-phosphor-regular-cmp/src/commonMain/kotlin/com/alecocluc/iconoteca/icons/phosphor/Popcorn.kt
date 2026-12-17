package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Popcorn: ImageVector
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
                moveTo(229.52f, 74.21f)
                arcToRelative(8f, 8f, 0f, false, false, -7.13f, -2f)
                arcTo(44f, 44f, 0f, false, false, 168f, 41.67f)
                arcToRelative(44f, 44f, 0f, false, false, -80f, 0f)
                arcToRelative(44f, 44f, 0f, false, false, -54.4f, 30.51f)
                arcToRelative(8f, 8f, 0f, false, false, -9.4f, 9.65f)
                lineTo(54.76f, 211.67f)
                arcTo(16f, 16f, 0f, false, false, 70.34f, 224f)
                horizontalLineTo(185.66f)
                arcToRelative(16f, 16f, 0f, false, false, 15.58f, -12.33f)
                lineTo(231.79f, 81.83f)
                arcTo(8f, 8f, 0f, false, false, 229.52f, 74.21f)
                close()
                moveTo(76f, 56f)
                arcToRelative(27.68f, 27.68f, 0f, false, true, 13.11f, 3.26f)
                arcToRelative(8f, 8f, 0f, false, false, 11.56f, -5.34f)
                arcToRelative(28f, 28f, 0f, false, true, 54.66f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 11.56f, 5.34f)
                arcTo(28f, 28f, 0f, false, true, 207f, 76.54f)
                lineToRelative(-38.56f, 11f)
                lineToRelative(-34.49f, -13.8f)
                arcToRelative(16f, 16f, 0f, false, false, -11.88f, 0f)
                lineTo(87.57f, 87.56f)
                lineTo(49f, 76.54f)
                arcTo(28f, 28f, 0f, false, true, 76f, 56f)
                close()
                moveTo(70.34f, 208f)
                lineTo(42.91f, 91.44f)
                lineToRelative(37.85f, 10.81f)
                lineTo(94.86f, 208f)
                close()
                moveTo(145f, 208f)
                horizontalLineTo(111f)
                lineTo(96.75f, 101.12f)
                lineTo(128f, 88.62f)
                lineToRelative(31.25f, 12.5f)
                close()
                moveToRelative(40.66f, 0f)
                horizontalLineTo(161.14f)
                lineToRelative(14.1f, -105.75f)
                lineToRelative(37.85f, -10.81f)
                close()
            }
        }.build()
        return _Popcorn!!
    }

@Suppress("ObjectPropertyName")
private var _Popcorn: ImageVector? = null

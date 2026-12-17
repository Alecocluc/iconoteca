package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TShirt: ImageVector
    get() {
        if (_TShirt != null) {
            return _TShirt!!
        }
        _TShirt = ImageVector.Builder(
            name = "TShirt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.64f, 63f)
                lineTo(194.87f, 34.74f)
                arcTo(5.93f, 5.93f, 0f, false, false, 192f, 34f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(26f, 26f, 0f, false, true, -52f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(64f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, -2.88f, 0.74f)
                lineTo(9.36f, 63f)
                arcTo(13.77f, 13.77f, 0f, false, false, 3.58f, 81.55f)
                lineToRelative(19.28f, 36.81f)
                arcTo(14.38f, 14.38f, 0f, false, false, 35.67f, 126f)
                horizontalLineTo(58f)
                verticalLineToRelative(82f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(126f)
                horizontalLineToRelative(22.34f)
                arcToRelative(14.38f, 14.38f, 0f, false, false, 12.81f, -7.64f)
                lineToRelative(19.28f, -36.81f)
                arcTo(13.77f, 13.77f, 0f, false, false, 246.64f, 63f)
                close()
                moveToRelative(-211f, 51f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -2.18f, -1.21f)
                lineTo(14.21f, 76f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, 0.9f, -2.47f)
                lineTo(58f, 50.11f)
                verticalLineTo(114f)
                close()
                moveTo(186f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(46f)
                horizontalLineTo(90.48f)
                arcToRelative(38f, 38f, 0f, false, false, 75f, 0f)
                horizontalLineTo(186f)
                close()
                moveToRelative(55.8f, -132f)
                lineToRelative(-19.28f, 36.8f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -2.18f, 1.21f)
                horizontalLineTo(198f)
                verticalLineTo(50.11f)
                lineToRelative(42.9f, 23.4f)
                arcTo(1.83f, 1.83f, 0f, false, true, 241.79f, 76f)
                close()
            }
        }.build()
        return _TShirt!!
    }

@Suppress("ObjectPropertyName")
private var _TShirt: ImageVector? = null

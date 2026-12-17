package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Aperture: ImageVector
    get() {
        if (_Aperture != null) {
            return _Aperture!!
        }
        _Aperture = ImageVector.Builder(
            name = "Aperture",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.71f, 57.29f)
                arcTo(100f, 100f, 0f, true, false, 57.29f, 198.71f)
                arcTo(100f, 100f, 0f, true, false, 198.71f, 57.29f)
                close()
                moveToRelative(10.37f, 114.27f)
                lineToRelative(-61f, -11.14f)
                lineTo(210.4f, 87f)
                arcToRelative(92.26f, 92.26f, 0f, false, true, -1.32f, 84.52f)
                close()
                moveTo(95.87f, 122.13f)
                lineTo(117f, 97.24f)
                lineToRelative(32.14f, 5.86f)
                lineToRelative(11f, 30.77f)
                lineTo(139f, 158.76f)
                lineToRelative(-32.14f, -5.86f)
                close()
                moveTo(206.24f, 79.58f)
                lineToRelative(-40.13f, 47.25f)
                lineTo(133.75f, 36.2f)
                arcToRelative(92.09f, 92.09f, 0f, false, true, 72.49f, 43.38f)
                close()
                moveTo(63f, 63f)
                arcToRelative(91.31f, 91.31f, 0f, false, true, 62.26f, -26.88f)
                lineTo(146f, 94.41f)
                lineTo(51.32f, 77.11f)
                arcTo(92.94f, 92.94f, 0f, false, true, 63f, 63f)
                close()
                moveToRelative(-16f, 21.49f)
                lineToRelative(61f, 11.14f)
                lineTo(45.6f, 169f)
                arcToRelative(92.26f, 92.26f, 0f, false, true, 1.32f, -84.52f)
                close()
                moveToRelative(2.84f, 92f)
                lineToRelative(40.13f, -47.25f)
                lineToRelative(32.36f, 90.63f)
                arcToRelative(92.09f, 92.09f, 0f, false, true, -72.49f, -43.38f)
                close()
                moveToRelative(143.29f, 16.63f)
                arcToRelative(91.31f, 91.31f, 0f, false, true, -62.26f, 26.88f)
                lineTo(110f, 161.59f)
                lineToRelative(94.72f, 17.3f)
                arcTo(92.94f, 92.94f, 0f, false, true, 193.05f, 193.05f)
                close()
            }
        }.build()
        return _Aperture!!
    }

@Suppress("ObjectPropertyName")
private var _Aperture: ImageVector? = null

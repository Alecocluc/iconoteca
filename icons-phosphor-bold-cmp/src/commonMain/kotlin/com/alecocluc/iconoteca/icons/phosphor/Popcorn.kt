package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Popcorn: ImageVector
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
                moveTo(232.28f, 71.32f)
                arcToRelative(12f, 12f, 0f, false, false, -7f, -3.25f)
                arcToRelative(48f, 48f, 0f, false, false, -55.19f, -31f)
                arcToRelative(48f, 48f, 0f, false, false, -84.24f, 0f)
                arcToRelative(48f, 48f, 0f, false, false, -55.19f, 31f)
                arcTo(12f, 12f, 0f, false, false, 20.32f, 82.75f)
                lineTo(50.87f, 212.58f)
                arcTo(19.92f, 19.92f, 0f, false, false, 70.34f, 228f)
                horizontalLineTo(185.66f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, 19.47f, -15.42f)
                lineTo(235.68f, 82.75f)
                arcTo(12f, 12f, 0f, false, false, 232.28f, 71.32f)
                close()
                moveTo(76f, 60f)
                arcToRelative(23.68f, 23.68f, 0f, false, true, 11.23f, 2.79f)
                arcToRelative(12f, 12f, 0f, false, false, 17.35f, -8f)
                arcToRelative(24f, 24f, 0f, false, true, 46.84f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 17.35f, 8f)
                arcTo(23.68f, 23.68f, 0f, false, true, 180f, 60f)
                arcToRelative(24f, 24f, 0f, false, true, 21.78f, 13.87f)
                lineToRelative(-33.13f, 9.46f)
                lineTo(135.43f, 70.05f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, -14.86f, 0f)
                lineTo(87.35f, 83.33f)
                lineTo(54.22f, 73.87f)
                arcTo(24f, 24f, 0f, false, true, 76f, 60f)
                close()
                moveToRelative(25.13f, 43.67f)
                lineTo(128f, 92.92f)
                lineToRelative(26.87f, 10.75f)
                lineTo(141.49f, 204f)
                horizontalLineToRelative(-27f)
                close()
                moveTo(48.36f, 97.16f)
                lineToRelative(28.78f, 8.22f)
                lineTo(90.29f, 204f)
                horizontalLineTo(73.5f)
                close()
                moveTo(182.5f, 204f)
                horizontalLineTo(165.71f)
                lineToRelative(13.15f, -98.62f)
                lineToRelative(28.78f, -8.22f)
                close()
            }
        }.build()
        return _Popcorn!!
    }

@Suppress("ObjectPropertyName")
private var _Popcorn: ImageVector? = null

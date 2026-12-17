package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.StarAndCrescent: ImageVector
    get() {
        if (_StarAndCrescent != null) {
            return _StarAndCrescent!!
        }
        _StarAndCrescent = ImageVector.Builder(
            name = "StarAndCrescent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 206.4f)
                arcToRelative(88f, 88f, 0f, true, true, 0f, -156.8f)
                arcToRelative(88f, 88f, 0f, false, false, 0f, 156.8f)
                close()
                moveToRelative(65.06f, -91.75f)
                lineTo(214.39f, 80f)
                lineToRelative(-21.8f, 26.4f)
                lineTo(160f, 98.33f)
                lineTo(177.46f, 128f)
                lineTo(160f, 157.67f)
                lineToRelative(32.59f, -8.07f)
                lineToRelative(21.8f, 26.4f)
                lineToRelative(2.67f, -34.65f)
                lineTo(248f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155.64f, 199.28f)
                arcToRelative(80f, 80f, 0f, false, true, 0f, -142.56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -14.25f)
                arcTo(94.93f, 94.93f, 0f, false, false, 112f, 32f)
                arcToRelative(96f, 96f, 0f, false, false, 0f, 192f)
                arcToRelative(94.93f, 94.93f, 0f, false, false, 43.64f, -10.47f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -14.25f)
                close()
                moveTo(112f, 208f)
                arcTo(80f, 80f, 0f, true, true, 134.4f, 51.16f)
                arcToRelative(96.08f, 96.08f, 0f, false, false, 0f, 153.68f)
                arcTo(79.82f, 79.82f, 0f, false, true, 112f, 208f)
                close()
                moveToRelative(139.17f, -87.35f)
                lineToRelative(-26.5f, -11.43f)
                lineToRelative(-2.31f, -29.84f)
                arcToRelative(8f, 8f, 0f, false, false, -14.14f, -4.47f)
                lineTo(189.63f, 97.42f)
                lineToRelative(-27.71f, -6.85f)
                arcToRelative(8f, 8f, 0f, false, false, -8.81f, 11.82f)
                lineTo(168.18f, 128f)
                lineToRelative(-15.07f, 25.61f)
                arcToRelative(8f, 8f, 0f, false, false, 8.81f, 11.82f)
                lineToRelative(27.71f, -6.85f)
                lineToRelative(18.59f, 22.51f)
                arcToRelative(8f, 8f, 0f, false, false, 14.14f, -4.47f)
                lineToRelative(2.31f, -29.84f)
                lineToRelative(26.5f, -11.43f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -14.7f)
                close()
                moveTo(213.89f, 134f)
                arcToRelative(8f, 8f, 0f, false, false, -4.8f, 6.73f)
                lineToRelative(-1.15f, 14.89f)
                lineToRelative(-9.18f, -11.11f)
                arcToRelative(8f, 8f, 0f, false, false, -6.17f, -2.91f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, -1.92f, 0.23f)
                lineToRelative(-14.12f, 3.5f)
                lineToRelative(7.81f, -13.27f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -8.12f)
                lineToRelative(-7.81f, -13.27f)
                lineToRelative(14.12f, 3.5f)
                arcToRelative(8f, 8f, 0f, false, false, 8.09f, -2.68f)
                lineToRelative(9.18f, -11.11f)
                lineToRelative(1.15f, 14.89f)
                arcToRelative(8f, 8f, 0f, false, false, 4.8f, 6.73f)
                lineToRelative(13.92f, 6f)
                close()
            }
        }.build()
        return _StarAndCrescent!!
    }

@Suppress("ObjectPropertyName")
private var _StarAndCrescent: ImageVector? = null

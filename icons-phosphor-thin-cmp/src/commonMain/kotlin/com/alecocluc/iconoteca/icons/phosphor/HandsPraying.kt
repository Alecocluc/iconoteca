package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandsPraying: ImageVector
    get() {
        if (_HandsPraying != null) {
            return _HandsPraying!!
        }
        _HandsPraying = ImageVector.Builder(
            name = "HandsPraying",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 182.83f)
                lineToRelative(-37f, -37f)
                lineTo(158.79f, 24.62f)
                arcTo(17.77f, 17.77f, 0f, false, false, 128f, 18.56f)
                arcToRelative(17.77f, 17.77f, 0f, false, false, -30.79f, 6.06f)
                lineTo(60.46f, 145.88f)
                lineToRelative(-36.95f, 37f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineTo(56.2f, 232.49f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(48.28f, -48.29f)
                arcToRelative(36f, 36f, 0f, false, false, 6.55f, -8.94f)
                arcToRelative(36f, 36f, 0f, false, false, 6.55f, 8.94f)
                lineToRelative(48.28f, 48.29f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32.69f, -32.69f)
                arcTo(12f, 12f, 0f, false, false, 232.49f, 182.83f)
                close()
                moveToRelative(-165f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(29.17f, 194.15f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineTo(44.68f, 173f)
                lineTo(83f, 211.32f)
                close()
                moveToRelative(48.29f, -48.28f)
                lineTo(88.68f, 205.66f)
                lineTo(50.34f, 167.32f)
                lineToRelative(16.48f, -16.49f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 1f, -1.67f)
                lineToRelative(37f, -122.22f)
                arcTo(9.78f, 9.78f, 0f, false, true, 124f, 29.78f)
                verticalLineToRelative(129f)
                arcTo(27.81f, 27.81f, 0f, false, true, 115.8f, 178.55f)
                close()
                moveToRelative(16.2f, -19.8f)
                verticalLineToRelative(-129f)
                arcToRelative(9.78f, 9.78f, 0f, false, true, 19.14f, -2.84f)
                lineToRelative(37f, 122.22f)
                arcToRelative(3.92f, 3.92f, 0f, false, false, 1f, 1.67f)
                lineToRelative(17.38f, 17.38f)
                lineToRelative(-39.18f, 37.51f)
                lineTo(140.2f, 178.55f)
                arcTo(27.81f, 27.81f, 0f, false, true, 132f, 158.75f)
                close()
                moveToRelative(94.83f, 35.4f)
                lineToRelative(-32.68f, 32.68f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(173f, 211.38f)
                lineToRelative(39.18f, -37.51f)
                lineToRelative(14.61f, 14.62f)
                arcTo(4f, 4f, 0f, false, true, 226.83f, 194.15f)
                close()
            }
        }.build()
        return _HandsPraying!!
    }

@Suppress("ObjectPropertyName")
private var _HandsPraying: ImageVector? = null

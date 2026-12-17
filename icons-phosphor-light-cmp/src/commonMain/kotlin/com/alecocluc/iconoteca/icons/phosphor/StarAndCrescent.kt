package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.StarAndCrescent: ImageVector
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
            ) {
                moveTo(154.73f, 201.06f)
                arcToRelative(82f, 82f, 0f, false, true, 0f, -146.12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10.69f)
                arcTo(93f, 93f, 0f, false, false, 112f, 34f)
                arcToRelative(94f, 94f, 0f, false, false, 0f, 188f)
                arcToRelative(93f, 93f, 0f, false, false, 42.73f, -10.25f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10.69f)
                close()
                moveTo(112f, 210f)
                arcTo(82f, 82f, 0f, true, true, 138.81f, 50.47f)
                arcToRelative(94f, 94f, 0f, false, false, 0f, 155.06f)
                arcTo(81.4f, 81.4f, 0f, false, true, 112f, 210f)
                close()
                moveToRelative(138.38f, -87.51f)
                lineToRelative(-27.61f, -11.91f)
                lineToRelative(-2.4f, -31f)
                arcToRelative(6f, 6f, 0f, false, false, -10.61f, -3.36f)
                lineTo(190.37f, 99.67f)
                lineToRelative(-28.93f, -7.16f)
                arcToRelative(6f, 6f, 0f, false, false, -6.61f, 8.87f)
                lineTo(170.5f, 128f)
                lineToRelative(-15.67f, 26.62f)
                arcToRelative(6f, 6f, 0f, false, false, 6.61f, 8.87f)
                lineToRelative(28.93f, -7.16f)
                lineToRelative(19.39f, 23.49f)
                arcToRelative(6f, 6f, 0f, false, false, 10.61f, -3.36f)
                lineToRelative(2.4f, -31f)
                lineToRelative(27.61f, -11.91f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(-35.69f, 13.35f)
                arcToRelative(6f, 6f, 0f, false, false, -3.61f, 5f)
                lineToRelative(-1.53f, 19.83f)
                lineToRelative(-12.33f, -14.94f)
                arcToRelative(6f, 6f, 0f, false, false, -4.63f, -2.18f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, -1.44f, 0.18f)
                lineToRelative(-18.74f, 4.63f)
                lineTo(182.64f, 131f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -6.08f)
                lineToRelative(-10.23f, -17.37f)
                lineToRelative(18.74f, 4.63f)
                arcToRelative(6f, 6f, 0f, false, false, 6.07f, -2f)
                lineToRelative(12.33f, -14.94f)
                lineToRelative(1.53f, 19.83f)
                arcToRelative(6f, 6f, 0f, false, false, 3.61f, 5f)
                lineTo(232.86f, 128f)
                close()
            }
        }.build()
        return _StarAndCrescent!!
    }

@Suppress("ObjectPropertyName")
private var _StarAndCrescent: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.StarAndCrescent: ImageVector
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
                moveTo(153.82f, 53.16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -7.13f)
                arcTo(91.09f, 91.09f, 0f, false, false, 112f, 36f)
                arcToRelative(92f, 92f, 0f, false, false, 0f, 184f)
                arcToRelative(91.09f, 91.09f, 0f, false, false, 41.82f, -10f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -7.13f)
                arcToRelative(84f, 84f, 0f, false, true, 0f, -149.68f)
                close()
                moveTo(100f, 128f)
                arcToRelative(91.63f, 91.63f, 0f, false, false, 43.21f, 78f)
                arcTo(83.23f, 83.23f, 0f, false, true, 112f, 212f)
                arcToRelative(84f, 84f, 0f, false, true, 0f, -168f)
                arcToRelative(83.23f, 83.23f, 0f, false, true, 31.21f, 6f)
                arcTo(91.63f, 91.63f, 0f, false, false, 100f, 128f)
                close()
                moveToRelative(149.58f, -3.67f)
                lineToRelative(-28.71f, -12.4f)
                lineToRelative(-2.49f, -32.24f)
                arcToRelative(4f, 4f, 0f, false, false, -7.08f, -2.24f)
                lineToRelative(-20.19f, 24.46f)
                lineTo(161f, 94.45f)
                arcToRelative(4f, 4f, 0f, false, false, -4.41f, 5.91f)
                lineTo(172.82f, 128f)
                lineToRelative(-16.27f, 27.64f)
                arcToRelative(4f, 4f, 0f, false, false, 4.41f, 5.91f)
                lineToRelative(30.15f, -7.46f)
                lineToRelative(20.19f, 24.46f)
                arcToRelative(4f, 4f, 0f, false, false, 3.09f, 1.45f)
                arcToRelative(3.81f, 3.81f, 0f, false, false, 1.2f, -0.19f)
                arcToRelative(4f, 4f, 0f, false, false, 2.79f, -3.5f)
                lineToRelative(2.49f, -32.24f)
                lineToRelative(28.71f, -12.4f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -7.34f)
                close()
                moveToRelative(-34.1f, 13.35f)
                arcToRelative(4f, 4f, 0f, false, false, -2.4f, 3.36f)
                lineToRelative(-1.92f, 24.77f)
                lineToRelative(-15.49f, -18.76f)
                arcToRelative(4f, 4f, 0f, false, false, -3.08f, -1.45f)
                arcToRelative(4f, 4f, 0f, false, false, -1f, 0.12f)
                lineToRelative(-23.36f, 5.78f)
                lineTo(180.91f, 130f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -4.06f)
                lineTo(168.27f, 104.5f)
                lineToRelative(23.36f, 5.78f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -1.33f)
                lineToRelative(15.49f, -18.76f)
                lineTo(213.08f, 115f)
                arcToRelative(4f, 4f, 0f, false, false, 2.4f, 3.36f)
                lineTo(237.9f, 128f)
                close()
            }
        }.build()
        return _StarAndCrescent!!
    }

@Suppress("ObjectPropertyName")
private var _StarAndCrescent: ImageVector? = null

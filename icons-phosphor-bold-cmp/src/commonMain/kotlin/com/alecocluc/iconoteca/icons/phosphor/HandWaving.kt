package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandWaving: ImageVector
    get() {
        if (_HandWaving != null) {
            return _HandWaving!!
        }
        _HandWaving = ImageVector.Builder(
            name = "HandWaving",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81.61f, 247.27f)
                arcToRelative(12f, 12f, 0f, false, true, -16.8f, 2.41f)
                arcTo(131.23f, 131.23f, 0f, false, true, 29.67f, 210f)
                arcToRelative(12f, 12f, 0f, true, true, 20.79f, -12f)
                arcToRelative(107.45f, 107.45f, 0f, false, false, 28.73f, 32.48f)
                arcTo(12f, 12f, 0f, false, true, 81.61f, 247.27f)
                close()
                moveTo(223.66f, 98f)
                arcTo(92f, 92f, 0f, false, true, 64.31f, 190f)
                lineToRelative(-38f, -65.82f)
                arcTo(32f, 32f, 0f, false, true, 45.46f, 77.33f)
                lineTo(45f, 76.46f)
                arcTo(32f, 32f, 0f, false, true, 81f, 29.55f)
                arcTo(31.7f, 31.7f, 0f, false, true, 90.62f, 34f)
                arcTo(32f, 32f, 0f, false, true, 143f, 38.31f)
                lineTo(155.52f, 60f)
                arcToRelative(32f, 32f, 0f, false, true, 50.14f, 6.84f)
                close()
                moveToRelative(-20.78f, 12f)
                lineToRelative(-18f, -31.18f)
                arcToRelative(8f, 8f, 0f, false, false, -13.87f, 8f)
                horizontalLineToRelative(0f)
                lineToRelative(10f, 17.31f)
                arcToRelative(12f, 12f, 0f, false, true, -4.39f, 16.39f)
                arcToRelative(28f, 28f, 0f, false, false, -10.25f, 38.25f)
                arcToRelative(12f, 12f, 0f, false, true, -20.79f, 12f)
                arcTo(52.09f, 52.09f, 0f, false, true, 154.93f, 107f)
                lineTo(122.24f, 50.31f)
                arcToRelative(8f, 8f, 0f, false, false, -13.86f, 8f)
                lineToRelative(26f, 45f)
                arcToRelative(12f, 12f, 0f, false, true, -20.79f, 12f)
                lineToRelative(-34f, -58.89f)
                arcToRelative(8f, 8f, 0f, false, false, -10.92f, -2.93f)
                arcToRelative(8f, 8f, 0f, false, false, -2.93f, 10.93f)
                lineToRelative(38f, 65.81f)
                arcToRelative(12f, 12f, 0f, true, true, -20.79f, 12f)
                lineToRelative(-22f, -38.1f)
                arcToRelative(8f, 8f, 0f, true, false, -13.85f, 8f)
                lineTo(85.1f, 178f)
                arcToRelative(68f, 68f, 0f, false, false, 117.78f, -68f)
                close()
                moveTo(240.3f, 46.81f)
                arcToRelative(71.5f, 71.5f, 0f, false, false, -43.72f, -33.55f)
                arcToRelative(12f, 12f, 0f, false, false, -6.21f, 23.19f)
                arcToRelative(47.65f, 47.65f, 0f, false, true, 29.15f, 22.36f)
                arcToRelative(12f, 12f, 0f, true, false, 20.78f, -12f)
                close()
            }
        }.build()
        return _HandWaving!!
    }

@Suppress("ObjectPropertyName")
private var _HandWaving: ImageVector? = null

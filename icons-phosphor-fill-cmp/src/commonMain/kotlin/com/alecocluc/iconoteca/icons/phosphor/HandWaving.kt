package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HandWaving: ImageVector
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
                moveTo(184.27f, 29.93f)
                arcToRelative(8f, 8f, 0f, false, true, 9.8f, -5.66f)
                curveToRelative(15.9f, 4.27f, 29f, 14.11f, 36.86f, 27.73f)
                arcToRelative(8f, 8f, 0f, false, true, -13.86f, 8f)
                curveToRelative(-5.72f, -9.92f, -15.36f, -17.12f, -27.14f, -20.27f)
                arcTo(8f, 8f, 0f, false, true, 184.27f, 29.93f)
                close()
                moveTo(79.58f, 225.72f)
                curveToRelative(-9.38f, -7.4f, -17.22f, -16.84f, -24.65f, -29.72f)
                arcToRelative(8f, 8f, 0f, false, false, -13.86f, 8f)
                curveToRelative(8.49f, 14.7f, 17.57f, 25.59f, 28.6f, 34.28f)
                arcToRelative(8f, 8f, 0f, false, false, 9.91f, -12.56f)
                close()
                moveTo(196.19f, 58.42f)
                arcToRelative(16f, 16f, 0f, true, false, -27.71f, 16f)
                lineToRelative(16f, 27.71f)
                arcToRelative(8f, 8f, 0f, false, true, -2.93f, 10.93f)
                arcToRelative(32f, 32f, 0f, false, false, -11.71f, 43.71f)
                arcToRelative(8f, 8f, 0f, false, true, -13.86f, 8f)
                arcToRelative(48.07f, 48.07f, 0f, false, true, 11f, -61f)
                lineTo(126.63f, 33.92f)
                arcToRelative(16f, 16f, 0f, false, false, -27.72f, 16f)
                lineToRelative(32f, 55.43f)
                arcToRelative(8f, 8f, 0f, false, true, -13.85f, 8f)
                lineToRelative(-40f, -69.29f)
                arcToRelative(16f, 16f, 0f, false, false, -27.72f, 16f)
                lineToRelative(44f, 76.21f)
                arcToRelative(8f, 8f, 0f, true, true, -13.85f, 8f)
                lineToRelative(-28f, -48.49f)
                arcToRelative(16f, 16f, 0f, true, false, -27.72f, 16f)
                lineToRelative(44f, 76.21f)
                arcToRelative(88f, 88f, 0f, false, false, 152.42f, -88f)
                close()
            }
        }.build()
        return _HandWaving!!
    }

@Suppress("ObjectPropertyName")
private var _HandWaving: ImageVector? = null

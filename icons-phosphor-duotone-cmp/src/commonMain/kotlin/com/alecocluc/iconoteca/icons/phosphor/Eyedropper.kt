package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Eyedropper: ImageVector
    get() {
        if (_Eyedropper != null) {
            return _Eyedropper!!
        }
        _Eyedropper = ImageVector.Builder(
            name = "Eyedropper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(207.8f, 87.6f)
                lineToRelative(-25.37f, 25.53f)
                lineToRelative(4.89f, 4.88f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 22.64f)
                lineToRelative(-9f, 9f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-60.68f, -60.7f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(9f, -9f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 0f)
                lineToRelative(4.88f, 4.89f)
                lineToRelative(25f, -25.11f)
                curveToRelative(10.79f, -10.79f, 28.37f, -11.45f, 39.45f, -1f)
                arcTo(28f, 28f, 0f, false, true, 207.8f, 87.6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 67.3f)
                arcToRelative(35.79f, 35.79f, 0f, false, false, -11.26f, -25.66f)
                curveToRelative(-14f, -13.28f, -36.72f, -12.78f, -50.62f, 1.13f)
                lineTo(142.8f, 62.2f)
                arcToRelative(24f, 24f, 0f, false, false, -33.14f, 0.77f)
                lineToRelative(-9f, 9f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.64f)
                lineToRelative(2f, 2.06f)
                lineToRelative(-51f, 51f)
                arcToRelative(39.75f, 39.75f, 0f, false, false, -10.53f, 38f)
                lineToRelative(-8f, 18.41f)
                arcTo(13.68f, 13.68f, 0f, false, false, 36f, 219.3f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, 17.71f, 3.35f)
                lineTo(71.23f, 215f)
                arcToRelative(39.89f, 39.89f, 0f, false, false, 37.06f, -10.75f)
                lineToRelative(51f, -51f)
                lineToRelative(2.06f, 2.06f)
                arcToRelative(16f, 16f, 0f, false, false, 22.62f, 0f)
                lineToRelative(9f, -9f)
                arcToRelative(24f, 24f, 0f, false, false, 0.74f, -33.18f)
                lineToRelative(19.75f, -19.87f)
                arcTo(35.75f, 35.75f, 0f, false, false, 224f, 67.3f)
                close()
                moveTo(97f, 193f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 6f)
                arcToRelative(8f, 8f, 0f, false, false, -5.55f, 0.31f)
                lineToRelative(-18.1f, 7.91f)
                lineTo(57f, 189.41f)
                arcToRelative(8f, 8f, 0f, false, false, 0.25f, -5.75f)
                arcTo(23.88f, 23.88f, 0f, false, true, 63f, 159f)
                lineToRelative(51f, -51f)
                lineToRelative(33.94f, 34f)
                close()
                moveTo(202.13f, 82f)
                lineToRelative(-25.37f, 25.52f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.3f)
                lineToRelative(4.89f, 4.89f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-9f, 9f)
                lineTo(112f, 83.26f)
                lineToRelative(9f, -9f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 0f)
                lineToRelative(4.89f, 4.89f)
                arcToRelative(8f, 8f, 0f, false, false, 5.65f, 2.34f)
                horizontalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.36f)
                lineToRelative(24.94f, -25.09f)
                curveToRelative(7.81f, -7.82f, 20.5f, -8.18f, 28.29f, -0.81f)
                arcToRelative(20f, 20f, 0f, false, true, 0.39f, 28.7f)
                close()
            }
        }.build()
        return _Eyedropper!!
    }

@Suppress("ObjectPropertyName")
private var _Eyedropper: ImageVector? = null

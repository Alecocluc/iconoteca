package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Fan: ImageVector
    get() {
        if (_Fan != null) {
            return _Fan!!
        }
        _Fan = ImageVector.Builder(
            name = "Fan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136.5f, 150.45f)
                arcTo(52f, 52f, 0f, true, true, 33f, 155.13f)
                lineToRelative(71.91f, -20.54f)
                horizontalLineToRelative(0f)
                arcTo(24f, 24f, 0f, false, false, 128f, 152f)
                arcToRelative(23.75f, 23.75f, 0f, false, false, 8.5f, -1.56f)
                close()
                moveToRelative(-32.19f, -26.31f)
                horizontalLineToRelative(0f)
                arcToRelative(24f, 24f, 0f, false, true, 29.52f, -19.42f)
                horizontalLineToRelative(0f)
                lineTo(152f, 32.17f)
                arcToRelative(52f, 52f, 0f, true, false, -47.69f, 92f)
                close()
                moveTo(201f, 105.5f)
                arcToRelative(52f, 52f, 0f, false, false, -57.84f, 3.91f)
                horizontalLineToRelative(0f)
                arcToRelative(24f, 24f, 0f, false, true, 2.06f, 35.26f)
                horizontalLineToRelative(0f)
                lineToRelative(53.74f, 52f)
                arcToRelative(52f, 52f, 0f, false, false, 2f, -91.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233f, 135f)
                arcToRelative(60f, 60f, 0f, false, false, -89.62f, -35.45f)
                lineToRelative(16.39f, -65.44f)
                arcToRelative(8f, 8f, 0f, false, false, -3.45f, -8.68f)
                arcTo(60f, 60f, 0f, true, false, 95.69f, 128.91f)
                lineTo(30.82f, 147.44f)
                arcToRelative(8f, 8f, 0f, false, false, -5.8f, 7.32f)
                arcToRelative(60f, 60f, 0f, false, false, 44.42f, 60.66f)
                arcToRelative(60.52f, 60.52f, 0f, false, false, 15.62f, 2.07f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 59.88f, -62f)
                lineToRelative(48.48f, 46.92f)
                arcToRelative(8f, 8f, 0f, false, false, 9.25f, 1.35f)
                arcTo(60f, 60f, 0f, false, false, 233f, 135f)
                close()
                moveToRelative(-121f, -7f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 128f)
                close()
                moveTo(80f, 76f)
                arcToRelative(44f, 44f, 0f, false, true, 62.75f, -39.82f)
                lineTo(127.77f, 96f)
                arcTo(32f, 32f, 0f, false, false, 99.85f, 112.8f)
                arcTo(43.85f, 43.85f, 0f, false, true, 80f, 76f)
                close()
                moveToRelative(27f, 119.57f)
                arcToRelative(44f, 44f, 0f, false, true, -65.86f, -34.43f)
                lineToRelative(59.31f, -16.94f)
                arcTo(32f, 32f, 0f, false, false, 128f, 160f)
                lineToRelative(0.91f, 0f)
                arcTo(43.82f, 43.82f, 0f, false, true, 107f, 195.57f)
                close()
                moveToRelative(106.17f, -23f)
                arcToRelative(43.92f, 43.92f, 0f, false, true, -13f, 14.14f)
                lineToRelative(-44.32f, -42.89f)
                arcToRelative(31.91f, 31.91f, 0f, false, false, -0.59f, -32.57f)
                arcToRelative(44f, 44f, 0f, false, true, 57.91f, 61.32f)
                close()
            }
        }.build()
        return _Fan!!
    }

@Suppress("ObjectPropertyName")
private var _Fan: ImageVector? = null

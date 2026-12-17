package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandsClapping: ImageVector
    get() {
        if (_HandsClapping != null) {
            return _HandsClapping!!
        }
        _HandsClapping = ImageVector.Builder(
            name = "HandsClapping",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170f, 24f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(34.87f, 15.25f)
                arcToRelative(6f, 6f, 0f, false, false, 8.25f, -2f)
                lineToRelative(8f, -13.11f)
                arcToRelative(6f, 6f, 0f, true, false, -10.24f, -6.25f)
                lineToRelative(-8f, 13.11f)
                arcTo(6f, 6f, 0f, false, false, 204.87f, 39.25f)
                close()
                moveToRelative(44.5f, 14.92f)
                arcToRelative(6f, 6f, 0f, false, false, -7.55f, -3.88f)
                lineToRelative(-15f, 4.85f)
                arcToRelative(6f, 6f, 0f, false, false, 1.84f, 11.72f)
                arcToRelative(5.91f, 5.91f, 0f, false, false, 1.84f, -0.3f)
                lineToRelative(15f, -4.84f)
                arcTo(6f, 6f, 0f, false, false, 249.37f, 54.17f)
                close()
                moveTo(219.54f, 94.49f)
                arcToRelative(77.71f, 77.71f, 0f, false, true, -12.63f, 94.4f)
                arcTo(78f, 78f, 0f, false, true, 64.22f, 207f)
                lineToRelative(-35f, -60.63f)
                arcToRelative(24f, 24f, 0f, false, true, 20.79f, -36f)
                lineToRelative(-5.61f, -9.73f)
                arcTo(24f, 24f, 0f, false, true, 63.85f, 64.71f)
                arcToRelative(24f, 24f, 0f, false, true, 39.71f, -26.25f)
                arcToRelative(24f, 24f, 0f, false, true, 41.8f, -0.45f)
                lineTo(159f, 61.59f)
                arcToRelative(24f, 24f, 0f, false, true, 41.56f, 0f)
                close()
                moveTo(114.18f, 56f)
                horizontalLineToRelative(0f)
                lineToRelative(6.09f, 10.56f)
                arcToRelative(23.61f, 23.61f, 0f, false, true, 4.86f, 6f)
                lineToRelative(13.63f, 23.56f)
                arcToRelative(23.95f, 23.95f, 0f, false, true, 19.36f, -12f)
                lineTo(135f, 44f)
                arcToRelative(12f, 12f, 0f, false, false, -20.79f, 12f)
                close()
                moveTo(75f, 60.15f)
                lineTo(81.1f, 70.71f)
                arcTo(23.69f, 23.69f, 0f, false, true, 83.33f, 73f)
                arcTo(23.92f, 23.92f, 0f, false, true, 103f, 60.57f)
                lineTo(95.79f, 48.15f)
                arcTo(12f, 12f, 0f, false, false, 75f, 60.15f)
                close()
                moveTo(195.52f, 185.09f)
                arcTo(65.62f, 65.62f, 0f, false, false, 188.93f, 135f)
                lineToRelative(-19f, -32.91f)
                arcToRelative(12f, 12f, 0f, false, false, -21.19f, 11.22f)
                lineToRelative(11.4f, 19.7f)
                arcToRelative(6f, 6f, 0f, true, true, -10.39f, 6f)
                lineToRelative(-35f, -60.5f)
                arcTo(12f, 12f, 0f, false, false, 93.9f, 90.4f)
                lineTo(118.53f, 133f)
                arcToRelative(6f, 6f, 0f, true, true, -10.39f, 6f)
                lineTo(75.57f, 82.66f)
                arcToRelative(12f, 12f, 0f, false, false, -20.78f, 12f)
                lineToRelative(36f, 62.36f)
                arcToRelative(6f, 6f, 0f, false, true, -10.39f, 6f)
                lineToRelative(-20f, -34.64f)
                arcToRelative(12f, 12f, 0f, false, false, -20.79f, 12f)
                lineToRelative(35f, 60.63f)
                arcToRelative(66f, 66f, 0f, false, false, 120.91f, -15.92f)
                close()
                moveToRelative(13.63f, -84.6f)
                lineToRelative(-19f, -32.91f)
                arcToRelative(12f, 12f, 0f, false, false, -20.79f, 12f)
                horizontalLineToRelative(0f)
                lineToRelative(6.1f, 10.57f)
                arcToRelative(24f, 24f, 0f, false, true, 4.86f, 5.94f)
                lineToRelative(19f, 32.91f)
                arcToRelative(77.68f, 77.68f, 0f, false, true, 10.44f, 36.51f)
                arcTo(65.8f, 65.8f, 0f, false, false, 209.15f, 100.49f)
                close()
            }
        }.build()
        return _HandsClapping!!
    }

@Suppress("ObjectPropertyName")
private var _HandsClapping: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.StarHalf: ImageVector
    get() {
        if (_StarHalf != null) {
            return _StarHalf!!
        }
        _StarHalf = ImageVector.Builder(
            name = "StarHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.13f, 117.4f)
                lineTo(231.89f, 122f)
                arcToRelative(12f, 12f, 0f, false, true, -17.28f, -16.52f)
                arcTo(12f, 12f, 0f, false, true, 217f, 81.58f)
                lineToRelative(8.7f, 0.75f)
                arcToRelative(20f, 20f, 0f, false, true, 11.39f, 35.07f)
                close()
                moveToRelative(-60.88f, 21.27f)
                arcToRelative(20f, 20f, 0f, false, false, -6.35f, 19.63f)
                lineToRelative(2.86f, 12.41f)
                arcToRelative(12f, 12f, 0f, true, false, 23.39f, -5.4f)
                lineToRelative(-2.34f, -10.11f)
                lineToRelative(6.08f, -5.31f)
                arcToRelative(12f, 12f, 0f, true, false, -15.78f, -18.08f)
                close()
                moveToRelative(-22f, 66.58f)
                arcToRelative(12f, 12f, 0f, false, true, -16.49f, 4f)
                lineTo(128f, 203.34f)
                lineTo(79f, 233.1f)
                arcToRelative(20f, 20f, 0f, false, true, -29.8f, -21.66f)
                lineToRelative(13f, -56.24f)
                lineTo(18.87f, 117.4f)
                arcTo(20f, 20f, 0f, false, true, 30.26f, 82.33f)
                lineToRelative(57f, -4.93f)
                lineToRelative(22.3f, -53.14f)
                arcToRelative(20f, 20f, 0f, false, true, 36.82f, 0f)
                lineToRelative(22.3f, 53.14f)
                lineToRelative(8.33f, 0.72f)
                arcTo(12f, 12f, 0f, false, true, 175f, 102f)
                lineToRelative(-10.77f, -0.93f)
                arcToRelative(19.92f, 19.92f, 0f, false, true, -16.69f, -12.19f)
                lineTo(140f, 71f)
                verticalLineTo(182.55f)
                lineToRelative(10.23f, 6.21f)
                arcTo(12f, 12f, 0f, false, true, 154.26f, 205.25f)
                close()
                moveTo(116f, 182.55f)
                verticalLineTo(71f)
                lineToRelative(-7.51f, 17.89f)
                arcTo(19.92f, 19.92f, 0f, false, true, 91.8f, 101.1f)
                lineToRelative(-50.14f, 4.34f)
                lineToRelative(38.09f, 33.23f)
                arcTo(20f, 20f, 0f, false, true, 86.1f, 158.3f)
                lineTo(74.71f, 207.62f)
                close()
                moveToRelative(89.39f, 22.76f)
                arcToRelative(12f, 12f, 0f, false, false, -23.7f, 2.57f)
                arcToRelative(12f, 12f, 0f, false, false, -11.92f, 20.83f)
                lineTo(177f, 233.1f)
                arcToRelative(20f, 20f, 0f, false, false, 29.8f, -21.66f)
                close()
            }
        }.build()
        return _StarHalf!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf: ImageVector? = null

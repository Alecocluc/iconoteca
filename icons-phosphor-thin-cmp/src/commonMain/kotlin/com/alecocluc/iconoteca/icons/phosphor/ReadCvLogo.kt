package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ReadCvLogo: ImageVector
    get() {
        if (_ReadCvLogo != null) {
            return _ReadCvLogo!!
        }
        _ReadCvLogo = ImageVector.Builder(
            name = "ReadCvLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.09f, 43.19f)
                lineToRelative(-130.25f, -23f)
                arcToRelative(12f, 12f, 0f, false, false, -13.91f, 9.73f)
                lineToRelative(-29.75f, 169f)
                arcToRelative(12f, 12f, 0f, false, false, 9.73f, 13.9f)
                lineToRelative(130.26f, 23f)
                arcToRelative(11.58f, 11.58f, 0f, false, false, 2.11f, 0.19f)
                arcToRelative(12f, 12f, 0f, false, false, 11.79f, -9.92f)
                lineToRelative(29.75f, -169f)
                arcTo(12f, 12f, 0f, false, false, 210.09f, 43.19f)
                close()
                moveToRelative(1.85f, 12.51f)
                lineToRelative(-29.75f, 169f)
                arcToRelative(4f, 4f, 0f, false, true, -4.63f, 3.25f)
                lineToRelative(-130.26f, -23f)
                arcToRelative(4f, 4f, 0f, false, true, -3.24f, -4.63f)
                lineToRelative(29.75f, -169f)
                arcToRelative(4f, 4f, 0f, false, true, 4.63f, -3.25f)
                lineToRelative(130.26f, 23f)
                arcTo(4f, 4f, 0f, false, true, 211.94f, 55.7f)
                close()
                moveToRelative(-27.8f, 19.47f)
                arcToRelative(4f, 4f, 0f, false, true, -3.93f, 3.3f)
                arcToRelative(4.14f, 4.14f, 0f, false, true, -0.7f, -0.06f)
                lineToRelative(-83f, -14.66f)
                arcToRelative(4f, 4f, 0f, true, true, 1.39f, -7.88f)
                lineToRelative(83f, 14.66f)
                arcTo(4f, 4f, 0f, false, true, 184.14f, 75.17f)
                close()
                moveToRelative(-5.54f, 31.51f)
                arcToRelative(4f, 4f, 0f, false, true, -3.94f, 3.31f)
                arcToRelative(3.39f, 3.39f, 0f, false, true, -0.7f, -0.07f)
                lineTo(91f, 95.27f)
                arcToRelative(4f, 4f, 0f, true, true, 1.39f, -7.88f)
                lineToRelative(83f, 14.66f)
                arcTo(4f, 4f, 0f, false, true, 178.6f, 106.68f)
                close()
                moveToRelative(-47f, 24.19f)
                arcToRelative(4f, 4f, 0f, false, true, -3.94f, 3.3f)
                arcToRelative(4.23f, 4.23f, 0f, false, true, -0.7f, -0.06f)
                lineToRelative(-41.49f, -7.33f)
                arcToRelative(4f, 4f, 0f, true, true, 1.39f, -7.87f)
                lineToRelative(41.49f, 7.32f)
                arcTo(4f, 4f, 0f, false, true, 131.56f, 130.87f)
                close()
            }
        }.build()
        return _ReadCvLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ReadCvLogo: ImageVector? = null

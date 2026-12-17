package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PhoneSlash: ImageVector
    get() {
        if (_PhoneSlash != null) {
            return _PhoneSlash!!
        }
        _PhoneSlash = ImageVector.Builder(
            name = "PhoneSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(73.08f, 76.51f)
                arcToRelative(139.32f, 139.32f, 0f, false, false, -47.27f, 31.08f)
                curveToRelative(-19.25f, 19.26f, -21.11f, 47.65f, -4.52f, 69f)
                arcTo(14f, 14f, 0f, false, false, 37.39f, 181f)
                lineToRelative(49f, -17.37f)
                lineToRelative(0.22f, -0.09f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, 8.53f, -10.25f)
                lineToRelative(5.9f, -29.51f)
                arcToRelative(2f, 2f, 0f, false, true, 1.21f, -1.47f)
                arcToRelative(80.07f, 80.07f, 0f, false, true, 10f, -2.75f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(98.29f, 111f)
                arcToRelative(14f, 14f, 0f, false, false, -9f, 10.45f)
                lineTo(83.37f, 151f)
                arcToRelative(2f, 2f, 0f, false, true, -1.15f, 1.43f)
                lineTo(33.28f, 169.77f)
                lineToRelative(-0.22f, 0.08f)
                arcToRelative(2f, 2f, 0f, false, true, -2.29f, -0.58f)
                curveToRelative(-13f, -16.73f, -11.56f, -38.11f, 3.53f, -53.19f)
                arcTo(127.91f, 127.91f, 0f, false, true, 81.75f, 86f)
                lineToRelative(21.34f, 23.48f)
                curveTo(101.47f, 110f, 99.87f, 110.47f, 98.29f, 111f)
                close()
                moveToRelative(136.42f, 65.61f)
                arcToRelative(14f, 14f, 0f, false, true, -16.1f, 4.41f)
                lineToRelative(-9.28f, -3.29f)
                arcToRelative(6f, 6f, 0f, true, true, 4f, -11.31f)
                lineToRelative(9.38f, 3.33f)
                lineToRelative(0.22f, 0.08f)
                arcToRelative(2f, 2f, 0f, false, false, 2.29f, -0.58f)
                curveToRelative(13f, -16.73f, 11.56f, -38.11f, -3.53f, -53.19f)
                curveTo(195.64f, 90f, 158.86f, 76.2f, 120.83f, 78.19f)
                arcToRelative(6f, 6f, 0f, true, true, -0.63f, -12f)
                curveToRelative(41.44f, -2.15f, 81.52f, 12.93f, 110f, 41.39f)
                curveTo(249.44f, 126.85f, 251.3f, 155.24f, 234.71f, 176.63f)
                close()
            }
        }.build()
        return _PhoneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSlash: ImageVector? = null

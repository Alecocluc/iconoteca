package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FishSimple: ImageVector
    get() {
        if (_FishSimple != null) {
            return _FishSimple!!
        }
        _FishSimple = ImageVector.Builder(
            name = "FishSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166f, 76f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 166f, 76f)
                close()
                moveToRelative(32.13f, 89.36f)
                curveToRelative(-27f, 27f, -69.69f, 38f, -127.22f, 33.17f)
                quadToRelative(2.41f, 19f, 7f, 40.19f)
                arcToRelative(6f, 6f, 0f, false, true, -4.58f, 7.14f)
                arcToRelative(6.29f, 6.29f, 0f, false, true, -1.29f, 0.14f)
                arcToRelative(6f, 6f, 0f, false, true, -5.85f, -4.72f)
                quadToRelative(-5.08f, -23.21f, -7.55f, -44f)
                quadToRelative(-20.79f, -2.49f, -44f, -7.55f)
                arcTo(6f, 6f, 0f, false, true, 17.28f, 178f)
                quadToRelative(21.15f, 4.63f, 40.16f, 7.05f)
                curveTo(52.57f, 127.54f, 63.67f, 84.89f, 90.63f, 57.88f)
                curveToRelative(43.05f, -43.15f, 111.54f, -31f, 124.84f, -28.1f)
                arcToRelative(14.06f, 14.06f, 0f, false, true, 10.75f, 10.75f)
                curveTo(229.1f, 53.82f, 241.27f, 122.32f, 198.13f, 165.36f)
                close()
                moveToRelative(-9.06f, -7.93f)
                arcToRelative(102.05f, 102.05f, 0f, false, true, -90.5f, -90.5f)
                curveToRelative(-24.34f, 24.85f, -34f, 64.91f, -29f, 119.46f)
                curveTo(124.15f, 191.45f, 164.21f, 181.77f, 189.07f, 157.43f)
                close()
                moveTo(214.49f, 43.07f)
                arcToRelative(2f, 2f, 0f, false, false, -1.56f, -1.56f)
                arcToRelative(171f, 171f, 0f, false, false, -49.84f, -2.78f)
                curveToRelative(-21f, 2f, -38.8f, 8.24f, -53.08f, 18.43f)
                arcTo(90f, 90f, 0f, false, false, 198.84f, 146f)
                curveToRelative(10.19f, -14.28f, 16.39f, -32.06f, 18.43f, -53.08f)
                arcTo(171f, 171f, 0f, false, false, 214.49f, 43.07f)
                close()
            }
        }.build()
        return _FishSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FishSimple: ImageVector? = null

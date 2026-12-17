package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Campfire: ImageVector
    get() {
        if (_Campfire != null) {
            return _Campfire!!
        }
        _Campfire = ImageVector.Builder(
            name = "Campfire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.72f, 225.82f)
                arcToRelative(6f, 6f, 0f, false, true, -7.54f, 3.9f)
                lineTo(128f, 202.3f)
                lineTo(41.82f, 229.72f)
                arcToRelative(6f, 6f, 0f, true, true, -3.64f, -11.44f)
                lineToRelative(70f, -22.28f)
                lineToRelative(-70f, -22.28f)
                arcToRelative(6f, 6f, 0f, true, true, 3.64f, -11.44f)
                lineTo(128f, 189.7f)
                lineToRelative(86.18f, -27.42f)
                arcToRelative(6f, 6f, 0f, true, true, 3.64f, 11.44f)
                lineToRelative(-70f, 22.28f)
                lineToRelative(70f, 22.28f)
                arcTo(6f, 6f, 0f, false, true, 221.72f, 225.82f)
                close()
                moveTo(70f, 108f)
                curveToRelative(0f, -46.81f, 52.62f, -79.73f, 54.86f, -81.11f)
                arcToRelative(6f, 6f, 0f, false, true, 6.28f, 0f)
                curveTo(133.38f, 28.27f, 186f, 61.19f, 186f, 108f)
                arcToRelative(58f, 58f, 0f, false, true, -116f, 0f)
                close()
                moveToRelative(58f, 46f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, -18f)
                curveToRelative(0f, -15.48f, -12f, -27.43f, -18f, -32.44f)
                curveToRelative(-6f, 5f, -18f, 17f, -18f, 32.44f)
                arcTo(18f, 18f, 0f, false, false, 128f, 154f)
                close()
                moveTo(82f, 108f)
                arcToRelative(45.93f, 45.93f, 0f, false, false, 17f, 35.67f)
                arcTo(29.87f, 29.87f, 0f, false, true, 98f, 136f)
                curveToRelative(0f, -26.9f, 25.58f, -44.27f, 26.67f, -45f)
                arcToRelative(6f, 6f, 0f, false, true, 6.66f, 0f)
                curveToRelative(1.09f, 0.72f, 26.67f, 18.09f, 26.67f, 45f)
                arcToRelative(29.87f, 29.87f, 0f, false, true, -1f, 7.67f)
                arcTo(45.93f, 45.93f, 0f, false, false, 174f, 108f)
                curveToRelative(0f, -34.06f, -35.15f, -61.22f, -46f, -68.78f)
                curveTo(117.15f, 46.78f, 82f, 73.93f, 82f, 108f)
                close()
            }
        }.build()
        return _Campfire!!
    }

@Suppress("ObjectPropertyName")
private var _Campfire: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Campfire: ImageVector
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
                moveTo(223.62f, 226.42f)
                arcToRelative(8f, 8f, 0f, false, true, -10.05f, 5.2f)
                lineTo(128f, 204.39f)
                lineTo(42.43f, 231.62f)
                arcToRelative(8f, 8f, 0f, true, true, -4.85f, -15.25f)
                lineToRelative(64f, -20.37f)
                lineToRelative(-64f, -20.38f)
                arcToRelative(8f, 8f, 0f, true, true, 4.85f, -15.24f)
                lineTo(128f, 187.6f)
                lineToRelative(85.57f, -27.22f)
                arcToRelative(8f, 8f, 0f, true, true, 4.85f, 15.24f)
                lineToRelative(-64f, 20.38f)
                lineToRelative(64f, 20.37f)
                arcTo(8f, 8f, 0f, false, true, 223.62f, 226.42f)
                close()
                moveTo(68f, 108f)
                curveToRelative(0f, -20.1f, 9.77f, -40.87f, 28.24f, -60f)
                arcToRelative(156f, 156f, 0f, false, true, 27.57f, -22.76f)
                arcToRelative(8f, 8f, 0f, false, true, 8.38f, 0f)
                curveTo(134.47f, 26.59f, 188f, 60.08f, 188f, 108f)
                arcToRelative(60f, 60f, 0f, false, true, -120f, 0f)
                close()
                moveToRelative(60f, 44f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                curveToRelative(0f, -13.57f, -10f, -24.46f, -16f, -29.79f)
                curveToRelative(-6f, 5.33f, -16f, 16.22f, -16f, 29.79f)
                arcTo(16f, 16f, 0f, false, false, 128f, 152f)
                close()
                moveTo(84f, 108f)
                arcToRelative(43.83f, 43.83f, 0f, false, false, 12.09f, 30.24f)
                curveToRelative(0f, -0.74f, -0.09f, -1.49f, -0.09f, -2.24f)
                curveToRelative(0f, -28f, 26.44f, -45.91f, 27.56f, -46.66f)
                arcToRelative(8f, 8f, 0f, false, true, 8.88f, 0f)
                curveTo(133.56f, 90.09f, 160f, 108f, 160f, 136f)
                curveToRelative(0f, 0.75f, 0f, 1.5f, -0.09f, 2.24f)
                arcTo(43.83f, 43.83f, 0f, false, false, 172f, 108f)
                curveToRelative(0f, -32f, -32.26f, -58f, -44f, -66.34f)
                curveTo(116.27f, 50f, 84f, 76f, 84f, 108f)
                close()
            }
        }.build()
        return _Campfire!!
    }

@Suppress("ObjectPropertyName")
private var _Campfire: ImageVector? = null

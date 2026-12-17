package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Waves: ImageVector
    get() {
        if (_Waves != null) {
            return _Waves!!
        }
        _Waves = ImageVector.Builder(
            name = "Waves",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, 3.51f, -8.49f)
                arcTo(61.26f, 61.26f, 0f, false, true, 46.63f, 53.27f)
                arcTo(92.82f, 92.82f, 0f, false, true, 88f, 44f)
                curveToRelative(19.63f, 0f, 34f, 9.57f, 46.66f, 18f)
                curveToRelative(11.25f, 7.5f, 21f, 14f, 33.34f, 14f)
                curveToRelative(26.1f, 0f, 39.08f, -12.07f, 39.62f, -12.58f)
                arcTo(11.61f, 11.61f, 0f, false, true, 216f, 60f)
                arcToRelative(12f, 12f, 0f, false, true, 8.49f, 20.49f)
                arcToRelative(61.26f, 61.26f, 0f, false, true, -15.12f, 10.24f)
                arcTo(92.82f, 92.82f, 0f, false, true, 168f, 100f)
                curveToRelative(-19.63f, 0f, -34f, -9.57f, -46.66f, -18f)
                curveToRelative(-11.25f, -7.5f, -21f, -14f, -33.34f, -14f)
                curveTo(61.9f, 68f, 49f, 80f, 48.49f, 80.49f)
                arcTo(12f, 12f, 0f, false, true, 28f, 72f)
                close()
                moveTo(216f, 172f)
                arcToRelative(11.61f, 11.61f, 0f, false, false, -8.38f, 3.42f)
                curveTo(207.08f, 175.93f, 194.1f, 188f, 168f, 188f)
                curveToRelative(-12.37f, 0f, -22.09f, -6.48f, -33.34f, -14f)
                curveToRelative(-12.67f, -8.45f, -27f, -18f, -46.66f, -18f)
                arcToRelative(92.82f, 92.82f, 0f, false, false, -41.37f, 9.27f)
                arcToRelative(61.26f, 61.26f, 0f, false, false, -15.12f, 10.24f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                curveTo(49f, 192f, 61.9f, 180f, 88f, 180f)
                curveToRelative(12.37f, 0f, 22.09f, 6.48f, 33.34f, 14f)
                curveToRelative(12.67f, 8.45f, 27f, 18f, 46.66f, 18f)
                arcToRelative(92.82f, 92.82f, 0f, false, false, 41.37f, -9.27f)
                arcToRelative(61.26f, 61.26f, 0f, false, false, 15.12f, -10.24f)
                arcTo(12f, 12f, 0f, false, false, 216f, 172f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(11.61f, 11.61f, 0f, false, false, -8.38f, 3.42f)
                curveTo(207.08f, 119.93f, 194.1f, 132f, 168f, 132f)
                curveToRelative(-12.37f, 0f, -22.09f, -6.48f, -33.34f, -14f)
                curveToRelative(-12.67f, -8.45f, -27f, -18f, -46.66f, -18f)
                arcToRelative(92.82f, 92.82f, 0f, false, false, -41.37f, 9.27f)
                arcToRelative(61.26f, 61.26f, 0f, false, false, -15.12f, 10.24f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                curveTo(49f, 136f, 61.9f, 124f, 88f, 124f)
                curveToRelative(12.37f, 0f, 22.09f, 6.48f, 33.34f, 14f)
                curveToRelative(12.67f, 8.45f, 27f, 18f, 46.66f, 18f)
                arcToRelative(92.82f, 92.82f, 0f, false, false, 41.37f, -9.27f)
                arcToRelative(61.26f, 61.26f, 0f, false, false, 15.12f, -10.24f)
                arcTo(12f, 12f, 0f, false, false, 216f, 116f)
                close()
            }
        }.build()
        return _Waves!!
    }

@Suppress("ObjectPropertyName")
private var _Waves: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Fire: ImageVector
    get() {
        if (_Fire != null) {
            return _Fire!!
        }
        _Fire = ImageVector.Builder(
            name = "Fire",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(177.62f, 159.6f)
                arcToRelative(52f, 52f, 0f, false, true, -34f, 34f)
                arcToRelative(12.2f, 12.2f, 0f, false, true, -3.6f, 0.55f)
                arcToRelative(12f, 12f, 0f, false, true, -3.6f, -23.45f)
                arcToRelative(28f, 28f, 0f, false, false, 18.32f, -18.32f)
                arcToRelative(12f, 12f, 0f, false, true, 22.9f, 7.2f)
                close()
                moveTo(220f, 144f)
                arcToRelative(92f, 92f, 0f, false, true, -184f, 0f)
                curveToRelative(0f, -28.81f, 11.27f, -58.18f, 33.48f, -87.28f)
                arcToRelative(12f, 12f, 0f, false, true, 17.9f, -1.33f)
                lineTo(107.07f, 74.5f)
                lineTo(127f, 19.89f)
                arcToRelative(12f, 12f, 0f, false, true, 18.94f, -5.12f)
                curveTo(168.2f, 33.25f, 220f, 82.85f, 220f, 144f)
                close()
                moveToRelative(-24f, 0f)
                curveToRelative(0f, -41.71f, -30.61f, -78.39f, -52.52f, -99.29f)
                lineToRelative(-20.21f, 55.4f)
                arcToRelative(12f, 12f, 0f, false, true, -19.63f, 4.5f)
                lineTo(80.71f, 82.36f)
                curveTo(67f, 103.38f, 60f, 124.06f, 60f, 144f)
                arcToRelative(68f, 68f, 0f, false, false, 136f, 0f)
                close()
            }
        }.build()
        return _Fire!!
    }

@Suppress("ObjectPropertyName")
private var _Fire: ImageVector? = null

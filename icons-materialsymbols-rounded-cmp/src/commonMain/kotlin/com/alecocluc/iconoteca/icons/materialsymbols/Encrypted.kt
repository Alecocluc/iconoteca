package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Encrypted: ImageVector
    get() {
        if (_Encrypted != null) {
            return _Encrypted!!
        }
        _Encrypted = ImageVector.Builder(
            name = "Encrypted",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(447f, 600f)
                lineTo(513f, 600f)
                quadTo(519.75f, 600f, 524.88f, 594.37f)
                quadTo(530f, 588.75f, 528f, 582f)
                lineTo(506f, 455f)
                quadTo(526.47f, 445.85f, 538.23f, 428.45f)
                quadTo(550f, 411.06f, 550f, 390f)
                quadTo(550f, 361.12f, 529.41f, 340.56f)
                quadTo(508.82f, 320f, 479.91f, 320f)
                quadTo(451f, 320f, 430.5f, 340.56f)
                quadTo(410f, 361.12f, 410f, 390f)
                quadTo(410f, 411.06f, 421.77f, 428.45f)
                quadTo(433.53f, 445.85f, 454f, 455f)
                lineTo(432f, 582f)
                quadTo(430f, 588.75f, 435.13f, 594.37f)
                quadTo(440.25f, 600f, 447f, 600f)
                close()
                moveTo(470.12f, 875f)
                quadTo(465.56f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 436.89f)
                lineTo(160f, 241f)
                quadTo(160f, 221.74f, 170.88f, 206.34f)
                quadTo(181.75f, 190.93f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778.25f, 190.93f, 789.13f, 206.34f)
                quadTo(800f, 221.74f, 800f, 241f)
                lineTo(800f, 436.89f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494.44f, 874f, 489.88f, 875f)
                quadTo(485.32f, 876f, 480f, 876f)
                quadTo(474.68f, 876f, 470.12f, 875f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Encrypted!!
    }

@Suppress("ObjectPropertyName")
private var _Encrypted: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShieldWithHeart: ImageVector
    get() {
        if (_ShieldWithHeart != null) {
            return _ShieldWithHeart!!
        }
        _ShieldWithHeart = ImageVector.Builder(
            name = "ShieldWithHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 443f)
                quadTo(340f, 491f, 389f, 537.5f)
                quadTo(438f, 584f, 469.84f, 612.77f)
                quadTo(475f, 617f, 480f, 617f)
                quadTo(485f, 617f, 490.29f, 612.66f)
                quadTo(522f, 584f, 571f, 537.42f)
                quadTo(620f, 490.85f, 620f, 442.94f)
                quadTo(620f, 411f, 597.25f, 388.5f)
                quadTo(574.5f, 366f, 543f, 366f)
                quadTo(524f, 366f, 507.5f, 373.5f)
                quadTo(491f, 381f, 480f, 394f)
                quadTo(469.44f, 380.87f, 452.73f, 373.44f)
                quadTo(436.02f, 366f, 416.67f, 366f)
                quadTo(385f, 366f, 362.5f, 388.75f)
                quadTo(340f, 411.5f, 340f, 443f)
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
        return _ShieldWithHeart!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWithHeart: ImageVector? = null

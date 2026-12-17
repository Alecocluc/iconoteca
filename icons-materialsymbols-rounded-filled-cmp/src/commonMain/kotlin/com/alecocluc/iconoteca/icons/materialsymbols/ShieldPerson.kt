package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShieldPerson: ImageVector
    get() {
        if (_ShieldPerson != null) {
            return _ShieldPerson!!
        }
        _ShieldPerson = ImageVector.Builder(
            name = "ShieldPerson",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(577f, 469.83f)
                quadTo(617f, 429.66f, 617f, 372.83f)
                quadTo(617f, 316f, 576.83f, 276f)
                quadTo(536.66f, 236f, 479.83f, 236f)
                quadTo(423f, 236f, 383f, 276.17f)
                quadTo(343f, 316.34f, 343f, 373.17f)
                quadTo(343f, 430f, 383.17f, 470f)
                quadTo(423.34f, 510f, 480.17f, 510f)
                quadTo(537f, 510f, 577f, 469.83f)
                close()
                moveTo(480f, 817f)
                quadTo(540f, 797f, 588f, 757.5f)
                quadTo(636f, 718f, 671f, 667f)
                quadTo(626.33f, 645.98f, 578.03f, 634.99f)
                quadTo(529.72f, 624f, 479.86f, 624f)
                quadTo(430f, 624f, 381.79f, 634.99f)
                quadTo(333.58f, 645.98f, 289f, 667f)
                quadTo(324f, 718f, 372f, 757.5f)
                quadTo(420f, 797f, 480f, 817f)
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
            }
        }.build()
        return _ShieldPerson!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldPerson: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShieldPerson: ImageVector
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
                moveTo(480f, 879f)
                quadTo(332f, 841f, 246f, 716.46f)
                quadTo(160f, 591.92f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 591.92f, 714f, 716.46f)
                quadTo(628f, 841f, 480f, 879f)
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
            }
        }.build()
        return _ShieldPerson!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldPerson: ImageVector? = null

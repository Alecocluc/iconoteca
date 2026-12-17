package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BodyFat: ImageVector
    get() {
        if (_BodyFat != null) {
            return _BodyFat!!
        }
        _BodyFat = ImageVector.Builder(
            name = "BodyFat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 621f)
                lineTo(800f, 621f)
                lineTo(800f, 793f)
                quadTo(800f, 810.35f, 792.5f, 823.18f)
                quadTo(785f, 836f, 772f, 844f)
                quadTo(759f, 852f, 743.5f, 853.5f)
                quadTo(728f, 855f, 713f, 847f)
                lineTo(88f, 535f)
                quadTo(70.75f, 526.75f, 62.88f, 512.12f)
                quadTo(55f, 497.5f, 55f, 481.75f)
                quadTo(55f, 466f, 62.88f, 451.1f)
                quadTo(70.75f, 436.2f, 88f, 428f)
                lineTo(713f, 116f)
                quadTo(728.08f, 108f, 743.54f, 109.5f)
                quadTo(759f, 111f, 772f, 119f)
                quadTo(785f, 127f, 792.5f, 139.82f)
                quadTo(800f, 152.65f, 800f, 170f)
                lineTo(800f, 340f)
                lineTo(840f, 340f)
                lineTo(840f, 400f)
                lineTo(700f, 400f)
                lineTo(700f, 340f)
                lineTo(740f, 340f)
                lineTo(740f, 172f)
                lineTo(521f, 280f)
                quadTo(553f, 324f, 571.5f, 374.94f)
                quadTo(590f, 425.88f, 590f, 480f)
                quadTo(590f, 536f, 571f, 587f)
                quadTo(552f, 638f, 519f, 683f)
                lineTo(739f, 792f)
                lineTo(739f, 621f)
                lineTo(700f, 621f)
                lineTo(700f, 560f)
                lineTo(840f, 560f)
                lineTo(840f, 621f)
                close()
                moveTo(464f, 655f)
                quadTo(493f, 617f, 511.5f, 572.28f)
                quadTo(530f, 527.55f, 530f, 480f)
                quadTo(530f, 432f, 512f, 389f)
                quadTo(494f, 346f, 465f, 308f)
                lineTo(115f, 481f)
                lineTo(464f, 655f)
                close()
            }
        }.build()
        return _BodyFat!!
    }

@Suppress("ObjectPropertyName")
private var _BodyFat: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BodyFat: ImageVector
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
                lineTo(800f, 890f)
                lineTo(-19f, 482f)
                lineTo(800f, 73f)
                lineTo(800f, 340f)
                lineTo(840f, 340f)
                lineTo(840f, 400f)
                lineTo(700f, 400f)
                lineTo(700f, 340f)
                lineTo(740f, 340f)
                lineTo(740f, 172f)
                lineTo(521f, 280f)
                quadTo(553f, 324f, 571.5f, 375f)
                quadTo(590f, 426f, 590f, 480f)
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
                quadTo(493f, 617f, 511.5f, 572.5f)
                quadTo(530f, 528f, 530f, 480f)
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

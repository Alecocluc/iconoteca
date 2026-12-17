package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ConfirmationNumber: ImageVector
    get() {
        if (_ConfirmationNumber != null) {
            return _ConfirmationNumber!!
        }
        _ConfirmationNumber = ImageVector.Builder(
            name = "ConfirmationNumber",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 608f)
                quadTo(80f, 598f, 85.5f, 590.5f)
                quadTo(91f, 583f, 100f, 580f)
                quadTo(131f, 569f, 148.5f, 540.5f)
                quadTo(166f, 512f, 166f, 480f)
                quadTo(166f, 449f, 148.5f, 420f)
                quadTo(131f, 391f, 100f, 380f)
                quadTo(91f, 377f, 85.5f, 369.5f)
                quadTo(80f, 362f, 80f, 352f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 352f)
                quadTo(880f, 362f, 874.5f, 369.5f)
                quadTo(869f, 377f, 860f, 380f)
                quadTo(829f, 391f, 811.5f, 420f)
                quadTo(794f, 449f, 794f, 480f)
                quadTo(794f, 512f, 811.5f, 540.5f)
                quadTo(829f, 569f, 860f, 580f)
                quadTo(869f, 583f, 874.5f, 590.5f)
                quadTo(880f, 598f, 880f, 608f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(480f, 677f)
                quadTo(492f, 677f, 501f, 668f)
                quadTo(510f, 659f, 510f, 647f)
                quadTo(510f, 635f, 501f, 626f)
                quadTo(492f, 617f, 480f, 617f)
                quadTo(468f, 617f, 459f, 626f)
                quadTo(450f, 635f, 450f, 647f)
                quadTo(450f, 659f, 459f, 668f)
                quadTo(468f, 677f, 480f, 677f)
                close()
                moveTo(480f, 510f)
                quadTo(492f, 510f, 501f, 501f)
                quadTo(510f, 492f, 510f, 480f)
                quadTo(510f, 468f, 501f, 459f)
                quadTo(492f, 450f, 480f, 450f)
                quadTo(468f, 450f, 459f, 459f)
                quadTo(450f, 468f, 450f, 480f)
                quadTo(450f, 492f, 459f, 501f)
                quadTo(468f, 510f, 480f, 510f)
                close()
                moveTo(480f, 343f)
                quadTo(492f, 343f, 501f, 334f)
                quadTo(510f, 325f, 510f, 313f)
                quadTo(510f, 301f, 501f, 292f)
                quadTo(492f, 283f, 480f, 283f)
                quadTo(468f, 283f, 459f, 292f)
                quadTo(450f, 301f, 450f, 313f)
                quadTo(450f, 325f, 459f, 334f)
                quadTo(468f, 343f, 480f, 343f)
                close()
            }
        }.build()
        return _ConfirmationNumber!!
    }

@Suppress("ObjectPropertyName")
private var _ConfirmationNumber: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SwapCalls: ImageVector
    get() {
        if (_SwapCalls != null) {
            return _SwapCalls!!
        }
        _SwapCalls = ImageVector.Builder(
            name = "SwapCalls",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 760f)
                lineTo(80f, 610f)
                lineTo(125f, 565f)
                lineTo(200f, 640f)
                lineTo(200f, 315f)
                quadTo(200f, 250f, 245f, 205f)
                quadTo(290f, 160f, 355f, 160f)
                quadTo(420f, 160f, 465f, 205f)
                quadTo(510f, 250f, 510f, 315f)
                lineTo(510f, 604f)
                quadTo(510f, 643f, 538f, 671f)
                quadTo(566f, 699f, 605f, 699f)
                quadTo(644f, 699f, 672f, 671f)
                quadTo(700f, 643f, 700f, 604f)
                lineTo(700f, 280f)
                lineTo(625f, 355f)
                lineTo(580f, 310f)
                lineTo(730f, 160f)
                lineTo(880f, 310f)
                lineTo(835f, 355f)
                lineTo(760f, 280f)
                lineTo(760f, 604f)
                quadTo(760f, 669f, 715f, 714f)
                quadTo(670f, 759f, 605f, 759f)
                quadTo(540f, 759f, 495f, 714f)
                quadTo(450f, 669f, 450f, 604f)
                lineTo(450f, 315f)
                quadTo(450f, 276f, 422f, 248f)
                quadTo(394f, 220f, 355f, 220f)
                quadTo(316f, 220f, 288f, 248f)
                quadTo(260f, 276f, 260f, 315f)
                lineTo(260f, 640f)
                lineTo(335f, 565f)
                lineTo(380f, 610f)
                lineTo(230f, 760f)
                close()
            }
        }.build()
        return _SwapCalls!!
    }

@Suppress("ObjectPropertyName")
private var _SwapCalls: ImageVector? = null

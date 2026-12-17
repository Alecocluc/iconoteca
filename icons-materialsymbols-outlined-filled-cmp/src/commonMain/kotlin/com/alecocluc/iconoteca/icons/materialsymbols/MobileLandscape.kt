package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileLandscape: ImageVector
    get() {
        if (_MobileLandscape != null) {
            return _MobileLandscape!!
        }
        _MobileLandscape = ImageVector.Builder(
            name = "MobileLandscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 760f)
                quadTo(76f, 760f, 58f, 742f)
                quadTo(40f, 724f, 40f, 700f)
                lineTo(40f, 262f)
                quadTo(40f, 237f, 57.5f, 219.5f)
                quadTo(75f, 202f, 100f, 202f)
                lineTo(250f, 202f)
                quadTo(253f, 184f, 267f, 172f)
                quadTo(281f, 160f, 299f, 160f)
                lineTo(373f, 160f)
                quadTo(392f, 160f, 406f, 172f)
                quadTo(420f, 184f, 423f, 202f)
                lineTo(860f, 202f)
                quadTo(885f, 202f, 902.5f, 219.5f)
                quadTo(920f, 237f, 920f, 262f)
                lineTo(920f, 700f)
                quadTo(920f, 725f, 902.5f, 742.5f)
                quadTo(885f, 760f, 860f, 760f)
                lineTo(100f, 760f)
                close()
                moveTo(231f, 502f)
                quadTo(240f, 493f, 240f, 481f)
                quadTo(240f, 469f, 231f, 460f)
                quadTo(222f, 451f, 210f, 451f)
                quadTo(198f, 451f, 189f, 460f)
                quadTo(180f, 469f, 180f, 481f)
                quadTo(180f, 493f, 189f, 502f)
                quadTo(198f, 511f, 210f, 511f)
                quadTo(222f, 511f, 231f, 502f)
                close()
            }
        }.build()
        return _MobileLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _MobileLandscape: ImageVector? = null

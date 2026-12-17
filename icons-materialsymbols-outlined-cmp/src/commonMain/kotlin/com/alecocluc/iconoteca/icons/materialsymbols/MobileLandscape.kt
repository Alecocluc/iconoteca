package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileLandscape: ImageVector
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
                quadTo(40f, 237.25f, 57.63f, 219.62f)
                quadTo(75.25f, 202f, 100f, 202f)
                lineTo(250f, 202f)
                quadTo(253f, 184f, 266.95f, 172f)
                quadTo(280.91f, 160f, 298.58f, 160f)
                lineTo(373f, 160f)
                quadTo(392f, 160f, 406f, 172f)
                quadTo(420f, 184f, 423f, 202f)
                lineTo(860f, 202f)
                quadTo(884.75f, 202f, 902.38f, 219.62f)
                quadTo(920f, 237.25f, 920f, 262f)
                lineTo(920f, 700f)
                quadTo(920f, 724.75f, 902.38f, 742.37f)
                quadTo(884.75f, 760f, 860f, 760f)
                lineTo(100f, 760f)
                close()
                moveTo(860f, 700f)
                lineTo(860f, 262f)
                lineTo(100f, 262f)
                lineTo(100f, 700f)
                lineTo(860f, 700f)
                close()
                moveTo(100f, 262f)
                lineTo(100f, 700f)
                lineTo(100f, 262f)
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

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LastPage: ImageVector
    get() {
        if (_LastPage != null) {
            return _LastPage!!
        }
        _LastPage = ImageVector.Builder(
            name = "LastPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(421f, 480f)
                lineTo(250f, 309f)
                quadTo(241f, 300f, 241.5f, 288f)
                quadTo(242f, 276f, 251f, 267f)
                quadTo(260f, 258f, 272.5f, 258f)
                quadTo(285f, 258f, 294f, 267f)
                lineTo(486f, 459f)
                quadTo(491f, 464f, 493f, 469f)
                quadTo(495f, 474f, 495f, 480f)
                quadTo(495f, 486f, 493f, 491f)
                quadTo(491f, 496f, 486f, 501f)
                lineTo(293f, 694f)
                quadTo(284f, 703f, 272f, 702.5f)
                quadTo(260f, 702f, 251f, 693f)
                quadTo(242f, 684f, 242f, 671.5f)
                quadTo(242f, 659f, 251f, 650f)
                lineTo(421f, 480f)
                close()
                moveTo(711.5f, 248.5f)
                quadTo(720f, 257f, 720f, 270f)
                lineTo(720f, 690f)
                quadTo(720f, 703f, 711.5f, 711.5f)
                quadTo(703f, 720f, 690f, 720f)
                quadTo(677f, 720f, 668.5f, 711.5f)
                quadTo(660f, 703f, 660f, 690f)
                lineTo(660f, 270f)
                quadTo(660f, 257f, 668.5f, 248.5f)
                quadTo(677f, 240f, 690f, 240f)
                quadTo(703f, 240f, 711.5f, 248.5f)
                close()
            }
        }.build()
        return _LastPage!!
    }

@Suppress("ObjectPropertyName")
private var _LastPage: ImageVector? = null

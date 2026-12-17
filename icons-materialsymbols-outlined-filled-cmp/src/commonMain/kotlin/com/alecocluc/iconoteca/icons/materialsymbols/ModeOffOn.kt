package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ModeOffOn: ImageVector
    get() {
        if (_ModeOffOn != null) {
            return _ModeOffOn!!
        }
        _ModeOffOn = ImageVector.Builder(
            name = "ModeOffOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 473.5f)
                quadTo(450f, 465f, 450f, 452f)
                lineTo(450f, 106f)
                quadTo(450f, 93f, 458.5f, 84.5f)
                quadTo(467f, 76f, 480f, 76f)
                quadTo(493f, 76f, 501.5f, 84.5f)
                quadTo(510f, 93f, 510f, 106f)
                lineTo(510f, 452f)
                quadTo(510f, 465f, 501.5f, 473.5f)
                quadTo(493f, 482f, 480f, 482f)
                quadTo(467f, 482f, 458.5f, 473.5f)
                close()
                moveTo(339.5f, 813.5f)
                quadTo(274f, 785f, 225.5f, 736.5f)
                quadTo(177f, 688f, 148.5f, 622.5f)
                quadTo(120f, 557f, 120f, 482f)
                quadTo(120f, 418f, 142.5f, 358.5f)
                quadTo(165f, 299f, 207f, 251f)
                quadTo(216f, 241f, 229f, 240.5f)
                quadTo(242f, 240f, 252f, 250f)
                quadTo(260f, 258f, 258.5f, 270.5f)
                quadTo(257f, 283f, 249f, 293f)
                quadTo(215f, 332f, 197.5f, 381f)
                quadTo(180f, 430f, 180f, 482f)
                quadTo(180f, 607f, 267.5f, 694.5f)
                quadTo(355f, 782f, 480f, 782f)
                quadTo(605f, 782f, 692.5f, 694.5f)
                quadTo(780f, 607f, 780f, 482f)
                quadTo(780f, 429f, 762.5f, 380.5f)
                quadTo(745f, 332f, 711f, 292f)
                quadTo(703f, 282f, 702f, 270f)
                quadTo(701f, 258f, 709f, 250f)
                quadTo(719f, 240f, 733f, 241f)
                quadTo(747f, 242f, 756f, 253f)
                quadTo(798f, 301f, 819f, 360f)
                quadTo(840f, 419f, 840f, 482f)
                quadTo(840f, 557f, 811.5f, 622.5f)
                quadTo(783f, 688f, 734.5f, 736.5f)
                quadTo(686f, 785f, 620.5f, 813.5f)
                quadTo(555f, 842f, 480f, 842f)
                quadTo(405f, 842f, 339.5f, 813.5f)
                close()
            }
        }.build()
        return _ModeOffOn!!
    }

@Suppress("ObjectPropertyName")
private var _ModeOffOn: ImageVector? = null

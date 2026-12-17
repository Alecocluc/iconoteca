package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TiltArrowUp: ImageVector
    get() {
        if (_TiltArrowUp != null) {
            return _TiltArrowUp!!
        }
        _TiltArrowUp = ImageVector.Builder(
            name = "TiltArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155f, 840f)
                quadTo(126.28f, 840f, 108.14f, 817.5f)
                quadTo(90f, 795f, 96f, 767f)
                lineTo(230f, 167f)
                quadTo(235f, 147f, 251.5f, 133.5f)
                quadTo(268f, 120f, 289f, 120f)
                lineTo(671f, 120f)
                quadTo(692f, 120f, 708.5f, 133.5f)
                quadTo(725f, 147f, 730f, 167f)
                lineTo(864f, 767f)
                quadTo(870f, 795f, 851.86f, 817.5f)
                quadTo(833.72f, 840f, 805f, 840f)
                lineTo(155f, 840f)
                close()
                moveTo(154f, 780f)
                lineTo(805f, 780f)
                lineTo(671f, 180f)
                lineTo(288f, 180f)
                lineTo(154f, 780f)
                close()
                moveTo(450f, 433f)
                lineTo(450f, 630f)
                quadTo(450f, 642.75f, 458.68f, 651.37f)
                quadTo(467.35f, 660f, 480.18f, 660f)
                quadTo(493f, 660f, 501.5f, 651.37f)
                quadTo(510f, 642.75f, 510f, 630f)
                lineTo(510f, 433f)
                lineTo(563f, 486f)
                quadTo(572f, 495f, 584.1f, 495f)
                quadTo(596.2f, 495f, 605f, 486f)
                quadTo(614f, 477f, 614f, 465f)
                quadTo(614f, 453f, 605f, 444f)
                lineTo(501f, 340f)
                quadTo(492f, 331f, 480f, 331f)
                quadTo(468f, 331f, 459f, 340f)
                lineTo(355f, 444f)
                quadTo(346f, 453f, 346f, 465.16f)
                quadTo(346f, 477.32f, 354.61f, 486.16f)
                quadTo(364f, 495f, 376.1f, 495f)
                quadTo(388.2f, 495f, 397f, 486f)
                lineTo(450f, 433f)
                close()
                moveTo(805f, 780f)
                lineTo(154f, 780f)
                lineTo(805f, 780f)
                close()
            }
        }.build()
        return _TiltArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _TiltArrowUp: ImageVector? = null

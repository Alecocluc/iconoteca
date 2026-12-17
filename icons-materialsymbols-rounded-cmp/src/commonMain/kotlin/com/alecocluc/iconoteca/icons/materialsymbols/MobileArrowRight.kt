package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileArrowRight: ImageVector
    get() {
        if (_MobileArrowRight != null) {
            return _MobileArrowRight!!
        }
        _MobileArrowRight = ImageVector.Builder(
            name = "MobileArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(537f, 510f)
                lineTo(483f, 563f)
                quadTo(474f, 572f, 474.5f, 584f)
                quadTo(475f, 596f, 484f, 605f)
                quadTo(493f, 614f, 505f, 614f)
                quadTo(517f, 614f, 526f, 605f)
                lineTo(629f, 501f)
                quadTo(634f, 496f, 636f, 490.87f)
                quadTo(638f, 485.73f, 638f, 479.87f)
                quadTo(638f, 474f, 636f, 469f)
                quadTo(634f, 464f, 629f, 459f)
                lineTo(525f, 355f)
                quadTo(516f, 346f, 504.5f, 346f)
                quadTo(493f, 346f, 484f, 355f)
                quadTo(475f, 364f, 475f, 376f)
                quadTo(475f, 388f, 484f, 397f)
                lineTo(537f, 450f)
                lineTo(339f, 450f)
                quadTo(326f, 450f, 318f, 458.68f)
                quadTo(310f, 467.35f, 310f, 480.18f)
                quadTo(310f, 493f, 318.63f, 501.5f)
                quadTo(327.25f, 510f, 340f, 510f)
                lineTo(537f, 510f)
                close()
            }
        }.build()
        return _MobileArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowRight: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileArrowUpRight: ImageVector
    get() {
        if (_MobileArrowUpRight != null) {
            return _MobileArrowUpRight!!
        }
        _MobileArrowUpRight = ImageVector.Builder(
            name = "MobileArrowUpRight",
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
                moveTo(540f, 463f)
                lineTo(540f, 546f)
                quadTo(540f, 558.75f, 548.68f, 567.37f)
                quadTo(557.35f, 576f, 570.18f, 576f)
                quadTo(583f, 576f, 591.5f, 567.37f)
                quadTo(600f, 558.75f, 600f, 546f)
                lineTo(600f, 390f)
                quadTo(600f, 377.25f, 591.38f, 368.62f)
                quadTo(582.75f, 360f, 570f, 360f)
                lineTo(414f, 360f)
                quadTo(401.25f, 360f, 392.63f, 368.68f)
                quadTo(384f, 377.35f, 384f, 390.18f)
                quadTo(384f, 403f, 392.63f, 411.5f)
                quadTo(401.25f, 420f, 414f, 420f)
                lineTo(498f, 420f)
                lineTo(364f, 554f)
                quadTo(355f, 562.8f, 355f, 574.9f)
                quadTo(355f, 587f, 364.05f, 596f)
                quadTo(373.11f, 605f, 385.55f, 605f)
                quadTo(398f, 605f, 407f, 596f)
                lineTo(540f, 463f)
                close()
            }
        }.build()
        return _MobileArrowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowUpRight: ImageVector? = null

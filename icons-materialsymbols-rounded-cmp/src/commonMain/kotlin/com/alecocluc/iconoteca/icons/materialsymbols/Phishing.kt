package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Phishing: ImageVector
    get() {
        if (_Phishing != null) {
            return _Phishing!!
        }
        _Phishing = ImageVector.Builder(
            name = "Phishing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 770f)
                quadTo(200f, 700f, 200f, 600f)
                lineTo(200f, 420f)
                quadTo(200f, 410f, 209.5f, 406.5f)
                quadTo(219f, 403f, 226f, 410f)
                lineTo(355f, 539f)
                quadTo(364f, 548f, 364f, 560f)
                quadTo(364f, 572f, 355f, 581f)
                quadTo(346f, 590f, 333.5f, 590f)
                quadTo(321f, 590f, 312f, 581f)
                lineTo(260f, 529f)
                lineTo(260f, 600f)
                quadTo(260f, 675f, 312.5f, 727.5f)
                quadTo(365f, 780f, 440f, 780f)
                quadTo(515f, 780f, 567.5f, 727.5f)
                quadTo(620f, 675f, 620f, 600f)
                lineTo(620f, 466f)
                quadTo(585f, 455f, 562.5f, 426f)
                quadTo(540f, 397f, 540f, 360f)
                quadTo(540f, 323f, 562.5f, 294f)
                quadTo(585f, 265f, 620f, 254f)
                lineTo(620f, 110f)
                quadTo(620f, 97f, 628.5f, 88.5f)
                quadTo(637f, 80f, 650f, 80f)
                quadTo(663f, 80f, 671.5f, 88.5f)
                quadTo(680f, 97f, 680f, 110f)
                lineTo(680f, 254f)
                quadTo(715f, 265f, 737.5f, 294f)
                quadTo(760f, 323f, 760f, 360f)
                quadTo(760f, 397f, 737.5f, 426.5f)
                quadTo(715f, 456f, 680f, 466f)
                lineTo(680f, 600f)
                quadTo(680f, 700f, 610f, 770f)
                quadTo(540f, 840f, 440f, 840f)
                quadTo(340f, 840f, 270f, 770f)
                close()
                moveTo(685.5f, 395.5f)
                quadTo(700f, 381f, 700f, 360f)
                quadTo(700f, 339f, 685.5f, 324.5f)
                quadTo(671f, 310f, 650f, 310f)
                quadTo(629f, 310f, 614.5f, 324.5f)
                quadTo(600f, 339f, 600f, 360f)
                quadTo(600f, 381f, 614.5f, 395.5f)
                quadTo(629f, 410f, 650f, 410f)
                quadTo(671f, 410f, 685.5f, 395.5f)
                close()
                moveTo(650f, 360f)
                close()
            }
        }.build()
        return _Phishing!!
    }

@Suppress("ObjectPropertyName")
private var _Phishing: ImageVector? = null

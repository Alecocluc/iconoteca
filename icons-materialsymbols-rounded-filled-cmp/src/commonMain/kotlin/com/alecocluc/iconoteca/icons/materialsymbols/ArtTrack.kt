package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArtTrack: ImageVector
    get() {
        if (_ArtTrack != null) {
            return _ArtTrack!!
        }
        _ArtTrack = ImageVector.Builder(
            name = "ArtTrack",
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
                lineTo(40f, 260f)
                quadTo(40f, 236f, 58f, 218f)
                quadTo(76f, 200f, 100f, 200f)
                lineTo(540f, 200f)
                quadTo(564f, 200f, 582f, 218f)
                quadTo(600f, 236f, 600f, 260f)
                lineTo(600f, 700f)
                quadTo(600f, 724f, 582f, 742f)
                quadTo(564f, 760f, 540f, 760f)
                lineTo(100f, 760f)
                close()
                moveTo(296f, 580f)
                lineTo(248f, 514f)
                quadTo(243f, 508f, 236f, 508f)
                quadTo(229f, 508f, 224f, 514f)
                lineTo(174f, 579f)
                quadTo(168f, 587f, 172.5f, 595f)
                quadTo(177f, 603f, 186f, 603f)
                lineTo(451f, 603f)
                quadTo(460f, 603f, 464f, 595f)
                quadTo(468f, 587f, 463f, 579f)
                lineTo(393f, 486f)
                quadTo(388f, 480f, 381f, 480f)
                quadTo(374f, 480f, 369f, 486f)
                lineTo(296f, 580f)
                close()
                moveTo(708.5f, 751.5f)
                quadTo(700f, 743f, 700f, 730f)
                lineTo(700f, 230f)
                quadTo(700f, 217f, 708.5f, 208.5f)
                quadTo(717f, 200f, 730f, 200f)
                quadTo(743f, 200f, 751.5f, 208.5f)
                quadTo(760f, 217f, 760f, 230f)
                lineTo(760f, 730f)
                quadTo(760f, 743f, 751.5f, 751.5f)
                quadTo(743f, 760f, 730f, 760f)
                quadTo(717f, 760f, 708.5f, 751.5f)
                close()
                moveTo(868.5f, 751.5f)
                quadTo(860f, 743f, 860f, 730f)
                lineTo(860f, 230f)
                quadTo(860f, 217f, 868.5f, 208.5f)
                quadTo(877f, 200f, 890f, 200f)
                quadTo(903f, 200f, 911.5f, 208.5f)
                quadTo(920f, 217f, 920f, 230f)
                lineTo(920f, 730f)
                quadTo(920f, 743f, 911.5f, 751.5f)
                quadTo(903f, 760f, 890f, 760f)
                quadTo(877f, 760f, 868.5f, 751.5f)
                close()
            }
        }.build()
        return _ArtTrack!!
    }

@Suppress("ObjectPropertyName")
private var _ArtTrack: ImageVector? = null

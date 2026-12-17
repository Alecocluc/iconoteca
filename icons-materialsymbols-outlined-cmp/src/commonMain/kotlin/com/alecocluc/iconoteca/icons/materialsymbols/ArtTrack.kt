package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArtTrack: ImageVector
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
                moveTo(100f, 700f)
                lineTo(540f, 700f)
                lineTo(540f, 260f)
                lineTo(100f, 260f)
                lineTo(100f, 700f)
                close()
                moveTo(156f, 603f)
                lineTo(481f, 603f)
                lineTo(381f, 470f)
                lineTo(296f, 580f)
                lineTo(236f, 498f)
                lineTo(156f, 603f)
                close()
                moveTo(700f, 760f)
                lineTo(700f, 200f)
                lineTo(760f, 200f)
                lineTo(760f, 760f)
                lineTo(700f, 760f)
                close()
                moveTo(860f, 760f)
                lineTo(860f, 200f)
                lineTo(920f, 200f)
                lineTo(920f, 760f)
                lineTo(860f, 760f)
                close()
                moveTo(100f, 700f)
                lineTo(100f, 260f)
                lineTo(100f, 700f)
                close()
            }
        }.build()
        return _ArtTrack!!
    }

@Suppress("ObjectPropertyName")
private var _ArtTrack: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChevronLineUp: ImageVector
    get() {
        if (_ChevronLineUp != null) {
            return _ChevronLineUp!!
        }
        _ChevronLineUp = ImageVector.Builder(
            name = "ChevronLineUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 300f)
                quadTo(257f, 300f, 248.5f, 291.5f)
                quadTo(240f, 283f, 240f, 270f)
                quadTo(240f, 257f, 248.5f, 248.5f)
                quadTo(257f, 240f, 270f, 240f)
                lineTo(690f, 240f)
                quadTo(703f, 240f, 711.5f, 248.5f)
                quadTo(720f, 257f, 720f, 270f)
                quadTo(720f, 283f, 711.5f, 291.5f)
                quadTo(703f, 300f, 690f, 300f)
                lineTo(270f, 300f)
                close()
                moveTo(480f, 544f)
                lineTo(313f, 711f)
                quadTo(304f, 720f, 292f, 719.5f)
                quadTo(280f, 719f, 271f, 710f)
                quadTo(262f, 701f, 262f, 688.5f)
                quadTo(262f, 676f, 271f, 667f)
                lineTo(459f, 479f)
                quadTo(468f, 470f, 480f, 470f)
                quadTo(492f, 470f, 501f, 479f)
                lineTo(694f, 672f)
                quadTo(703f, 681f, 703f, 693f)
                quadTo(703f, 705f, 694f, 714f)
                quadTo(685f, 723f, 672.5f, 723f)
                quadTo(660f, 723f, 651f, 714f)
                lineTo(480f, 544f)
                close()
            }
        }.build()
        return _ChevronLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronLineUp: ImageVector? = null

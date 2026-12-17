package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SignalCellularNodata: ImageVector
    get() {
        if (_SignalCellularNodata != null) {
            return _SignalCellularNodata!!
        }
        _SignalCellularNodata = ImageVector.Builder(
            name = "SignalCellularNodata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(676f, 846f)
                lineTo(634f, 804f)
                lineTo(718f, 720f)
                lineTo(634f, 636f)
                lineTo(676f, 594f)
                lineTo(760f, 678f)
                lineTo(844f, 594f)
                lineTo(886f, 636f)
                lineTo(803f, 720f)
                lineTo(886f, 804f)
                lineTo(844f, 846f)
                lineTo(760f, 763f)
                lineTo(676f, 846f)
                close()
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 546f)
                quadTo(866f, 537f, 851.5f, 529.5f)
                quadTo(837f, 522f, 820f, 517f)
                lineTo(820f, 224f)
                lineTo(224f, 820f)
                lineTo(574f, 820f)
                quadTo(583f, 837f, 595.5f, 852f)
                quadTo(608f, 867f, 622f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(224f, 820f)
                lineTo(820f, 224f)
                lineTo(637f, 407f)
                lineTo(496.5f, 547.5f)
                lineTo(368.5f, 675.5f)
                lineTo(224f, 820f)
                close()
            }
        }.build()
        return _SignalCellularNodata!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularNodata: ImageVector? = null

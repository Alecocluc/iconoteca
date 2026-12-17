package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NetworkLocked: ImageVector
    get() {
        if (_NetworkLocked != null) {
            return _NetworkLocked!!
        }
        _NetworkLocked = ImageVector.Builder(
            name = "NetworkLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(715f, 880f)
                quadTo(700f, 880f, 686.5f, 866.5f)
                quadTo(673f, 853f, 673f, 838f)
                lineTo(673f, 716f)
                quadTo(673f, 701f, 686.5f, 687.5f)
                quadTo(700f, 674f, 715f, 674f)
                lineTo(715f, 634f)
                quadTo(715f, 598f, 738.5f, 573f)
                quadTo(762f, 548f, 797f, 548f)
                quadTo(832f, 548f, 855f, 573f)
                quadTo(878f, 598f, 878f, 634f)
                lineTo(878f, 674f)
                lineTo(879f, 674f)
                quadTo(893f, 674f, 906.5f, 687.5f)
                quadTo(920f, 701f, 920f, 716f)
                lineTo(920f, 838f)
                quadTo(920f, 853f, 906.5f, 866.5f)
                quadTo(893f, 880f, 879f, 880f)
                lineTo(715f, 880f)
                close()
                moveTo(755f, 674f)
                lineTo(839f, 674f)
                lineTo(839f, 634f)
                quadTo(839f, 614f, 827.5f, 601f)
                quadTo(816f, 588f, 797f, 588f)
                quadTo(777f, 588f, 766f, 601f)
                quadTo(755f, 614f, 755f, 634f)
                lineTo(755f, 674f)
                close()
                moveTo(152f, 880f)
                quadTo(132f, 880f, 124.5f, 861.5f)
                quadTo(117f, 843f, 131f, 829f)
                lineTo(829f, 131f)
                quadTo(843f, 117f, 861.5f, 124.5f)
                quadTo(880f, 132f, 880f, 152f)
                lineTo(880f, 458f)
                quadTo(880f, 471f, 871.5f, 479.5f)
                quadTo(863f, 488f, 850f, 488f)
                lineTo(797f, 488f)
                quadTo(720f, 488f, 666.5f, 541.5f)
                quadTo(613f, 595f, 613f, 672f)
                lineTo(613f, 850f)
                quadTo(613f, 863f, 604.5f, 871.5f)
                quadTo(596f, 880f, 583f, 880f)
                lineTo(152f, 880f)
                close()
            }
        }.build()
        return _NetworkLocked!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkLocked: ImageVector? = null

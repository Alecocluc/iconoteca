package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SignalCellularPause: ImageVector
    get() {
        if (_SignalCellularPause != null) {
            return _SignalCellularPause!!
        }
        _SignalCellularPause = ImageVector.Builder(
            name = "SignalCellularPause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(131f, 829f)
                lineTo(829f, 131f)
                quadTo(843f, 117f, 861.5f, 124.66f)
                quadTo(880f, 132.31f, 880f, 152f)
                lineTo(880f, 540f)
                quadTo(880f, 552.75f, 871.32f, 561.37f)
                quadTo(862.65f, 570f, 849.82f, 570f)
                quadTo(837f, 570f, 828.5f, 561.37f)
                quadTo(820f, 552.75f, 820f, 540f)
                lineTo(820f, 225f)
                lineTo(224f, 820f)
                lineTo(540f, 820f)
                quadTo(552.75f, 820f, 561.38f, 828.68f)
                quadTo(570f, 837.35f, 570f, 850.18f)
                quadTo(570f, 863f, 561.38f, 871.5f)
                quadTo(552.75f, 880f, 540f, 880f)
                lineTo(152f, 880f)
                quadTo(132.31f, 880f, 124.66f, 861.5f)
                quadTo(117f, 843f, 131f, 829f)
                close()
                moveTo(658.5f, 871.37f)
                quadTo(650f, 862.75f, 650f, 850f)
                lineTo(650f, 680f)
                quadTo(650f, 667.25f, 658.68f, 658.62f)
                quadTo(667.35f, 650f, 680.18f, 650f)
                quadTo(693f, 650f, 701.5f, 658.62f)
                quadTo(710f, 667.25f, 710f, 680f)
                lineTo(710f, 850f)
                quadTo(710f, 862.75f, 701.32f, 871.37f)
                quadTo(692.65f, 880f, 679.82f, 880f)
                quadTo(667f, 880f, 658.5f, 871.37f)
                close()
                moveTo(798.5f, 871.37f)
                quadTo(790f, 862.75f, 790f, 850f)
                lineTo(790f, 680f)
                quadTo(790f, 667.25f, 798.68f, 658.62f)
                quadTo(807.35f, 650f, 820.18f, 650f)
                quadTo(833f, 650f, 841.5f, 658.62f)
                quadTo(850f, 667.25f, 850f, 680f)
                lineTo(850f, 850f)
                quadTo(850f, 862.75f, 841.32f, 871.37f)
                quadTo(832.65f, 880f, 819.82f, 880f)
                quadTo(807f, 880f, 798.5f, 871.37f)
                close()
                moveTo(522f, 522f)
                close()
            }
        }.build()
        return _SignalCellularPause!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularPause: ImageVector? = null

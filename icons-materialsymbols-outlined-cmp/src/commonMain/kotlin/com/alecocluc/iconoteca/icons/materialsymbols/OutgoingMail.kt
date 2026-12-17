package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.OutgoingMail: ImageVector
    get() {
        if (_OutgoingMail != null) {
            return _OutgoingMail!!
        }
        _OutgoingMail = ImageVector.Builder(
            name = "OutgoingMail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(734f, 796f)
                lineTo(692f, 754f)
                lineTo(765f, 680f)
                lineTo(584f, 680f)
                lineTo(584f, 620f)
                lineTo(765f, 620f)
                lineTo(692f, 546f)
                lineTo(734f, 504f)
                lineTo(880f, 650f)
                lineTo(734f, 796f)
                close()
                moveTo(140f, 680f)
                quadTo(115.25f, 680f, 97.63f, 662.37f)
                quadTo(80f, 644.75f, 80f, 620f)
                lineTo(80f, 180f)
                quadTo(80f, 155.25f, 97.63f, 137.62f)
                quadTo(115.25f, 120f, 140f, 120f)
                lineTo(700f, 120f)
                quadTo(724.75f, 120f, 742.38f, 137.62f)
                quadTo(760f, 155.25f, 760f, 180f)
                lineTo(760f, 412f)
                quadTo(752.5f, 411f, 745f, 410.5f)
                quadTo(737.5f, 410f, 730f, 410f)
                quadTo(722f, 410f, 715f, 410.5f)
                quadTo(708f, 411f, 700f, 412f)
                lineTo(700f, 227f)
                lineTo(416f, 428f)
                lineTo(140f, 228f)
                lineTo(140f, 620f)
                lineTo(491f, 620f)
                quadTo(490f, 628f, 490f, 633.5f)
                lineTo(490f, 647.25f)
                quadTo(490f, 655.5f, 490.5f, 663.75f)
                quadTo(491f, 672f, 493f, 680f)
                lineTo(140f, 680f)
                close()
                moveTo(176f, 180f)
                lineTo(416f, 354f)
                lineTo(662f, 180f)
                lineTo(176f, 180f)
                close()
                moveTo(140f, 620f)
                lineTo(140f, 180f)
                lineTo(140f, 620f)
                close()
            }
        }.build()
        return _OutgoingMail!!
    }

@Suppress("ObjectPropertyName")
private var _OutgoingMail: ImageVector? = null

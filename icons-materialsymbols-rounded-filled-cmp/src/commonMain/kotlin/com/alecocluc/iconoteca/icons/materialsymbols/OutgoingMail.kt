package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OutgoingMail: ImageVector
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
                moveTo(765f, 680f)
                lineTo(614f, 680f)
                quadTo(601f, 680f, 592.5f, 671.5f)
                quadTo(584f, 663f, 584f, 650f)
                quadTo(584f, 637f, 592.5f, 628.5f)
                quadTo(601f, 620f, 614f, 620f)
                lineTo(765f, 620f)
                lineTo(713f, 567f)
                quadTo(705f, 558f, 704.5f, 546f)
                quadTo(704f, 534f, 713f, 525f)
                quadTo(722f, 516f, 734f, 516f)
                quadTo(746f, 516f, 755f, 525f)
                lineTo(859f, 629f)
                quadTo(864f, 634f, 866f, 639f)
                quadTo(868f, 644f, 868f, 650f)
                quadTo(868f, 656f, 866f, 661f)
                quadTo(864f, 666f, 859f, 671f)
                lineTo(755f, 775f)
                quadTo(746f, 784f, 734f, 784f)
                quadTo(722f, 784f, 713f, 775f)
                quadTo(704f, 766f, 704.5f, 754f)
                quadTo(705f, 742f, 713f, 733f)
                lineTo(765f, 680f)
                close()
                moveTo(416f, 428f)
                lineTo(700f, 249f)
                lineTo(700f, 180f)
                lineTo(416f, 354f)
                lineTo(140f, 180f)
                lineTo(140f, 254f)
                lineTo(416f, 428f)
                close()
                moveTo(140f, 680f)
                quadTo(115f, 680f, 97.5f, 662.5f)
                quadTo(80f, 645f, 80f, 620f)
                lineTo(80f, 180f)
                quadTo(80f, 155f, 97.5f, 137.5f)
                quadTo(115f, 120f, 140f, 120f)
                lineTo(700f, 120f)
                quadTo(725f, 120f, 742.5f, 137.5f)
                quadTo(760f, 155f, 760f, 180f)
                lineTo(760f, 386f)
                quadTo(760f, 397f, 752f, 403.5f)
                quadTo(744f, 410f, 733f, 410f)
                quadTo(684f, 409f, 639f, 425.5f)
                quadTo(594f, 442f, 559f, 477f)
                quadTo(524f, 512f, 506f, 558f)
                quadTo(488f, 604f, 490f, 653f)
                quadTo(491f, 664f, 484f, 672f)
                quadTo(477f, 680f, 466f, 680f)
                lineTo(140f, 680f)
                close()
            }
        }.build()
        return _OutgoingMail!!
    }

@Suppress("ObjectPropertyName")
private var _OutgoingMail: ImageVector? = null

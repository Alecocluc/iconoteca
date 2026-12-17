package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.OutgoingMail: ImageVector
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
                quadTo(601.25f, 680f, 592.63f, 671.32f)
                quadTo(584f, 662.65f, 584f, 649.82f)
                quadTo(584f, 637f, 592.63f, 628.5f)
                quadTo(601.25f, 620f, 614f, 620f)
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
                moveTo(140f, 680f)
                quadTo(115.25f, 680f, 97.63f, 662.37f)
                quadTo(80f, 644.75f, 80f, 620f)
                lineTo(80f, 180f)
                quadTo(80f, 155.25f, 97.63f, 137.62f)
                quadTo(115.25f, 120f, 140f, 120f)
                lineTo(700f, 120f)
                quadTo(724.75f, 120f, 742.38f, 137.62f)
                quadTo(760f, 155.25f, 760f, 180f)
                lineTo(760f, 382f)
                quadTo(760f, 394f, 750.95f, 403f)
                quadTo(741.89f, 412f, 729.82f, 412f)
                quadTo(717f, 412f, 708.5f, 403.37f)
                quadTo(700f, 394.75f, 700f, 382f)
                lineTo(700f, 227f)
                lineTo(416f, 428f)
                lineTo(140f, 228f)
                lineTo(140f, 620f)
                lineTo(461f, 620f)
                quadTo(473.75f, 620f, 482.38f, 628.68f)
                quadTo(491f, 637.35f, 491f, 650.18f)
                quadTo(491f, 663f, 482.38f, 671.5f)
                quadTo(473.75f, 680f, 461f, 680f)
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

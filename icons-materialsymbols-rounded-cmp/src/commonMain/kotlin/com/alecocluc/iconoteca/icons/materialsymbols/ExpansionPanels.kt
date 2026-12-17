package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ExpansionPanels: ImageVector
    get() {
        if (_ExpansionPanels != null) {
            return _ExpansionPanels!!
        }
        _ExpansionPanels = ImageVector.Builder(
            name = "ExpansionPanels",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 630f)
                lineTo(393f, 543f)
                quadTo(384f, 534f, 371f, 534f)
                quadTo(358f, 534f, 349f, 543f)
                quadTo(340f, 552f, 340f, 564.83f)
                quadTo(340f, 577.67f, 349f, 587f)
                lineTo(459f, 697f)
                quadTo(468f, 706f, 480f, 706f)
                quadTo(492f, 706f, 501f, 697f)
                lineTo(611f, 587f)
                quadTo(620f, 577.67f, 620f, 564.83f)
                quadTo(620f, 552f, 611f, 543f)
                quadTo(602f, 534f, 589.17f, 534f)
                quadTo(576.33f, 534f, 567f, 543f)
                lineTo(480f, 630f)
                close()
                moveTo(480f, 330f)
                lineTo(567f, 417f)
                quadTo(576f, 426f, 589f, 426f)
                quadTo(602f, 426f, 611f, 417f)
                quadTo(620f, 408f, 620f, 395.17f)
                quadTo(620f, 382.33f, 611f, 373f)
                lineTo(501f, 263f)
                quadTo(492f, 254f, 480f, 254f)
                quadTo(468f, 254f, 459f, 263f)
                lineTo(349f, 373f)
                quadTo(340f, 382f, 340f, 395f)
                quadTo(340f, 408f, 349f, 417f)
                quadTo(358f, 426f, 370.83f, 426f)
                quadTo(383.67f, 426f, 393f, 417f)
                lineTo(480f, 330f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _ExpansionPanels!!
    }

@Suppress("ObjectPropertyName")
private var _ExpansionPanels: ImageVector? = null

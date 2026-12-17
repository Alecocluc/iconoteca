package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileCancel: ImageVector
    get() {
        if (_MobileCancel != null) {
            return _MobileCancel!!
        }
        _MobileCancel = ImageVector.Builder(
            name = "MobileCancel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(480f, 522f)
                lineTo(571f, 613f)
                quadTo(580f, 622f, 592f, 622f)
                quadTo(604f, 622f, 613f, 613f)
                quadTo(622f, 604f, 622f, 592f)
                quadTo(622f, 580f, 613f, 571f)
                lineTo(522f, 480f)
                lineTo(613f, 389f)
                quadTo(622f, 380f, 622f, 368f)
                quadTo(622f, 356f, 613f, 347f)
                quadTo(604f, 338f, 592f, 338f)
                quadTo(580f, 338f, 571f, 347f)
                lineTo(480f, 438f)
                lineTo(389f, 347f)
                quadTo(380f, 338f, 368f, 338f)
                quadTo(356f, 338f, 347f, 347f)
                quadTo(338f, 356f, 338f, 368f)
                quadTo(338f, 380f, 347f, 389f)
                lineTo(438f, 480f)
                lineTo(347f, 571f)
                quadTo(338f, 580f, 338f, 592f)
                quadTo(338f, 604f, 347f, 613f)
                quadTo(356f, 622f, 368f, 622f)
                quadTo(380f, 622f, 389f, 613f)
                lineTo(480f, 522f)
                close()
            }
        }.build()
        return _MobileCancel!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCancel: ImageVector? = null

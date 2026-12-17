package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.InsertChart: ImageVector
    get() {
        if (_InsertChart != null) {
            return _InsertChart!!
        }
        _InsertChart = ImageVector.Builder(
            name = "InsertChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(292.5f, 416.62f)
                quadTo(284f, 425.25f, 284f, 438f)
                lineTo(284f, 653f)
                quadTo(284f, 665.75f, 292.68f, 674.37f)
                quadTo(301.35f, 683f, 314.18f, 683f)
                quadTo(327f, 683f, 335.5f, 674.37f)
                quadTo(344f, 665.75f, 344f, 653f)
                lineTo(344f, 438f)
                quadTo(344f, 425.25f, 335.32f, 416.62f)
                quadTo(326.65f, 408f, 313.82f, 408f)
                quadTo(301f, 408f, 292.5f, 416.62f)
                close()
                moveTo(458.5f, 285.62f)
                quadTo(450f, 294.25f, 450f, 307f)
                lineTo(450f, 653f)
                quadTo(450f, 665.75f, 458.68f, 674.37f)
                quadTo(467.35f, 683f, 480.18f, 683f)
                quadTo(493f, 683f, 501.5f, 674.37f)
                quadTo(510f, 665.75f, 510f, 653f)
                lineTo(510f, 307f)
                quadTo(510f, 294.25f, 501.32f, 285.62f)
                quadTo(492.65f, 277f, 479.82f, 277f)
                quadTo(467f, 277f, 458.5f, 285.62f)
                close()
                moveTo(624.5f, 543.62f)
                quadTo(616f, 552.25f, 616f, 565f)
                lineTo(616f, 653f)
                quadTo(616f, 665.75f, 624.68f, 674.37f)
                quadTo(633.35f, 683f, 646.18f, 683f)
                quadTo(659f, 683f, 667.5f, 674.37f)
                quadTo(676f, 665.75f, 676f, 653f)
                lineTo(676f, 565f)
                quadTo(676f, 552.25f, 667.32f, 543.62f)
                quadTo(658.65f, 535f, 645.82f, 535f)
                quadTo(633f, 535f, 624.5f, 543.62f)
                close()
            }
        }.build()
        return _InsertChart!!
    }

@Suppress("ObjectPropertyName")
private var _InsertChart: ImageVector? = null

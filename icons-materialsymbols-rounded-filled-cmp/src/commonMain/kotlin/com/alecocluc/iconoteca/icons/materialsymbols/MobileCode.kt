package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MobileCode: ImageVector
    get() {
        if (_MobileCode != null) {
            return _MobileCode!!
        }
        _MobileCode = ImageVector.Builder(
            name = "MobileCode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(723f, 40f, 740.5f, 57.5f)
                quadTo(758f, 75f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 267f)
                quadTo(800f, 281f, 800f, 299f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 581f)
                lineTo(625f, 581f)
                quadTo(546f, 581f, 490.5f, 636f)
                quadTo(435f, 691f, 435f, 770f)
                lineTo(435f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(810f, 878f)
                quadTo(801f, 886f, 789f, 886.5f)
                quadTo(777f, 887f, 768f, 878f)
                quadTo(759f, 869f, 759f, 857f)
                quadTo(759f, 845f, 768f, 836f)
                lineTo(834f, 770f)
                lineTo(768f, 704f)
                quadTo(759f, 695f, 759f, 683f)
                quadTo(759f, 671f, 768f, 662f)
                quadTo(777f, 653f, 789f, 653f)
                quadTo(801f, 653f, 810f, 662f)
                lineTo(898f, 749f)
                quadTo(907f, 758f, 907f, 770f)
                quadTo(907f, 782f, 898f, 791f)
                lineTo(810f, 878f)
                close()
                moveTo(604f, 878f)
                lineTo(516f, 791f)
                quadTo(507f, 782f, 507f, 770f)
                quadTo(507f, 758f, 516f, 749f)
                lineTo(604f, 662f)
                quadTo(613f, 654f, 625f, 653.5f)
                quadTo(637f, 653f, 646f, 662f)
                quadTo(655f, 671f, 655f, 683f)
                quadTo(655f, 695f, 646f, 704f)
                lineTo(580f, 770f)
                lineTo(646f, 836f)
                quadTo(655f, 845f, 655f, 857f)
                quadTo(655f, 869f, 646f, 878f)
                quadTo(637f, 887f, 625f, 887f)
                quadTo(613f, 887f, 604f, 878f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
            }
        }.build()
        return _MobileCode!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCode: ImageVector? = null

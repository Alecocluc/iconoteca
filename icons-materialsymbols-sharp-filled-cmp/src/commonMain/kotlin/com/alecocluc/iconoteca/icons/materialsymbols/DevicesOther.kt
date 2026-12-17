package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DevicesOther: ImageVector
    get() {
        if (_DevicesOther != null) {
            return _DevicesOther!!
        }
        _DevicesOther = ImageVector.Builder(
            name = "DevicesOther",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 220f)
                lineTo(501f, 220f)
                lineTo(501f, 440f)
                lineTo(313f, 440f)
                lineTo(287f, 534f)
                quadTo(266f, 557f, 253.5f, 586.5f)
                quadTo(241f, 616f, 241f, 650f)
                quadTo(241f, 684f, 253.5f, 713.5f)
                quadTo(266f, 743f, 287f, 766f)
                lineTo(296f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(359f, 800f)
                lineTo(340f, 734f)
                quadTo(322f, 719f, 311.5f, 697.5f)
                quadTo(301f, 676f, 301f, 650f)
                quadTo(301f, 624f, 311.5f, 602.5f)
                quadTo(322f, 581f, 340f, 566f)
                lineTo(359f, 500f)
                lineTo(463f, 500f)
                lineTo(482f, 566f)
                quadTo(500f, 581f, 510.5f, 602.5f)
                quadTo(521f, 624f, 521f, 650f)
                quadTo(521f, 676f, 510.5f, 697.5f)
                quadTo(500f, 719f, 482f, 734f)
                lineTo(463f, 800f)
                lineTo(359f, 800f)
                close()
                moveTo(411f, 720f)
                quadTo(442f, 720f, 461.5f, 699.5f)
                quadTo(481f, 679f, 481f, 650f)
                quadTo(481f, 621f, 460f, 600.5f)
                quadTo(439f, 580f, 411f, 580f)
                quadTo(383f, 580f, 362f, 600f)
                quadTo(341f, 620f, 341f, 650f)
                quadTo(341f, 680f, 361f, 700f)
                quadTo(381f, 720f, 411f, 720f)
                close()
                moveTo(721f, 440f)
                quadTo(733f, 440f, 742f, 431f)
                quadTo(751f, 422f, 751f, 410f)
                quadTo(751f, 398f, 742f, 389f)
                quadTo(733f, 380f, 721f, 380f)
                quadTo(709f, 380f, 700f, 389f)
                quadTo(691f, 398f, 691f, 410f)
                quadTo(691f, 422f, 700f, 431f)
                quadTo(709f, 440f, 721f, 440f)
                close()
                moveTo(561f, 800f)
                lineTo(561f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 800f)
                lineTo(561f, 800f)
                close()
            }
        }.build()
        return _DevicesOther!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesOther: ImageVector? = null

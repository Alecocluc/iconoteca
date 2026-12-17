package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DevicesOff: ImageVector
    get() {
        if (_DevicesOff != null) {
            return _DevicesOff!!
        }
        _DevicesOff = ImageVector.Builder(
            name = "DevicesOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(838f, 923f)
                lineTo(715f, 800f)
                lineTo(606f, 800f)
                quadTo(588f, 800f, 574.5f, 786.5f)
                quadTo(561f, 773f, 561f, 755f)
                lineTo(561f, 646f)
                lineTo(501f, 586f)
                lineTo(501f, 680f)
                lineTo(180f, 680f)
                quadTo(156f, 680f, 138f, 662f)
                quadTo(120f, 644f, 120f, 620f)
                lineTo(120f, 220f)
                quadTo(120f, 216f, 120.5f, 213f)
                quadTo(121f, 210f, 122f, 207f)
                lineTo(38f, 123.38f)
                lineTo(80f, 81f)
                lineTo(881f, 881f)
                lineTo(838f, 923f)
                close()
                moveTo(501f, 416f)
                lineTo(245f, 160f)
                lineTo(780f, 160f)
                quadTo(804f, 160f, 822f, 178f)
                quadTo(840f, 196f, 840f, 220f)
                lineTo(606.5f, 220f)
                quadTo(561.7f, 220f, 531.37f, 251f)
                quadTo(501.04f, 282f, 501f, 326f)
                lineTo(501f, 416f)
                close()
                moveTo(869f, 784f)
                lineTo(561f, 476f)
                lineTo(561f, 325f)
                quadTo(561f, 307f, 574.5f, 293.5f)
                quadTo(588f, 280f, 606f, 280f)
                lineTo(835f, 280f)
                quadTo(853f, 280f, 866.5f, 293.5f)
                quadTo(880f, 307f, 880f, 325f)
                lineTo(880f, 755f)
                quadTo(880f, 763f, 876.8f, 770.5f)
                quadTo(873.6f, 778f, 869f, 784f)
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
                moveTo(80f, 800f)
                lineTo(80f, 740f)
                lineTo(501f, 740f)
                lineTo(501f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _DevicesOff!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesOff: ImageVector? = null

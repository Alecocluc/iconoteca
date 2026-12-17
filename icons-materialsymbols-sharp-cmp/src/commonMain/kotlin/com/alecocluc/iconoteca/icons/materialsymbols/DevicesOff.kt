package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DevicesOff: ImageVector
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
                moveTo(721f, 635f)
                close()
                moveTo(456f, 370f)
                close()
                moveTo(305f, 220f)
                lineTo(245f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 220f)
                lineTo(305f, 220f)
                close()
                moveTo(721f, 440f)
                quadTo(733f, 440f, 742f, 431f)
                quadTo(751f, 422f, 751f, 410f)
                quadTo(751f, 398f, 742f, 389f)
                quadTo(733f, 380f, 720.52f, 380f)
                quadTo(709f, 380f, 700f, 389f)
                quadTo(691f, 398f, 691f, 410.48f)
                quadTo(691f, 422f, 700f, 431f)
                quadTo(709f, 440f, 721f, 440f)
                close()
                moveTo(561f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 795f)
                lineTo(820f, 735f)
                lineTo(820f, 340f)
                lineTo(621f, 340f)
                lineTo(621f, 536f)
                lineTo(561f, 476f)
                lineTo(561f, 280f)
                close()
                moveTo(838f, 923f)
                lineTo(715f, 800f)
                lineTo(561f, 800f)
                lineTo(561f, 646f)
                lineTo(180f, 265f)
                lineTo(180f, 620f)
                lineTo(501f, 620f)
                lineTo(501f, 680f)
                lineTo(120f, 680f)
                lineTo(120f, 205f)
                lineTo(38f, 123f)
                lineTo(80f, 81f)
                lineTo(881f, 881f)
                lineTo(838f, 923f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 740f)
                lineTo(501f, 740f)
                lineTo(501f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(358f, 442f)
                close()
            }
        }.build()
        return _DevicesOff!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesOff: ImageVector? = null

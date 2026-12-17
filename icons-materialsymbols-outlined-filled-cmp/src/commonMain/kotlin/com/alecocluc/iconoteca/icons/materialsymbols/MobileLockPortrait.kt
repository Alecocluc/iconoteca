package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileLockPortrait: ImageVector
    get() {
        if (_MobileLockPortrait != null) {
            return _MobileLockPortrait!!
        }
        _MobileLockPortrait = ImageVector.Builder(
            name = "MobileLockPortrait",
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
                lineTo(758f, 860f)
                quadTo(758f, 885f, 740.5f, 902.5f)
                quadTo(723f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(390f, 640f)
                lineTo(570f, 640f)
                quadTo(582f, 640f, 591f, 631.5f)
                quadTo(600f, 623f, 600f, 611f)
                lineTo(600f, 470f)
                quadTo(600f, 457f, 591.5f, 448.5f)
                quadTo(583f, 440f, 570f, 440f)
                lineTo(560f, 440f)
                lineTo(560f, 400f)
                quadTo(560f, 367f, 536.5f, 343.5f)
                quadTo(513f, 320f, 480f, 320f)
                quadTo(447f, 320f, 423.5f, 343.5f)
                quadTo(400f, 367f, 400f, 400f)
                lineTo(400f, 440f)
                lineTo(390f, 440f)
                quadTo(377f, 440f, 368.5f, 448.5f)
                quadTo(360f, 457f, 360f, 470f)
                lineTo(360f, 610f)
                quadTo(360f, 623f, 368.5f, 631.5f)
                quadTo(377f, 640f, 390f, 640f)
                close()
                moveTo(430f, 440f)
                lineTo(430f, 400f)
                quadTo(430f, 380f, 445f, 366.5f)
                quadTo(460f, 353f, 480f, 353f)
                quadTo(500f, 353f, 515f, 366.5f)
                quadTo(530f, 380f, 530f, 400f)
                lineTo(530f, 440f)
                lineTo(430f, 440f)
                close()
            }
        }.build()
        return _MobileLockPortrait!!
    }

@Suppress("ObjectPropertyName")
private var _MobileLockPortrait: ImageVector? = null

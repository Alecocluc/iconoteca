package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileLockLandscape: ImageVector
    get() {
        if (_MobileLockLandscape != null) {
            return _MobileLockLandscape!!
        }
        _MobileLockLandscape = ImageVector.Builder(
            name = "MobileLockLandscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 760f)
                quadTo(76f, 760f, 58f, 742f)
                quadTo(40f, 724f, 40f, 700f)
                lineTo(40f, 262f)
                quadTo(40f, 237.25f, 57.63f, 219.62f)
                quadTo(75.25f, 202f, 100f, 202f)
                lineTo(250f, 202f)
                quadTo(253f, 184f, 266.95f, 172f)
                quadTo(280.91f, 160f, 298.58f, 160f)
                lineTo(373f, 160f)
                quadTo(392f, 160f, 406f, 172f)
                quadTo(420f, 184f, 423f, 202f)
                lineTo(860f, 202f)
                quadTo(884.75f, 202f, 902.38f, 219.62f)
                quadTo(920f, 237.25f, 920f, 262f)
                lineTo(920f, 700f)
                quadTo(920f, 724.75f, 902.38f, 742.37f)
                quadTo(884.75f, 760f, 860f, 760f)
                lineTo(100f, 760f)
                close()
                moveTo(860f, 700f)
                lineTo(860f, 262f)
                lineTo(100f, 262f)
                lineTo(100f, 700f)
                lineTo(860f, 700f)
                close()
                moveTo(100f, 262f)
                lineTo(100f, 700f)
                lineTo(100f, 262f)
                close()
                moveTo(390f, 640f)
                lineTo(570f, 640f)
                quadTo(582f, 640f, 591f, 631.66f)
                quadTo(600f, 623.33f, 600f, 611f)
                lineTo(600f, 470f)
                quadTo(600f, 457.25f, 591.38f, 448.62f)
                quadTo(582.75f, 440f, 570f, 440f)
                lineTo(560f, 440f)
                lineTo(560f, 400f)
                quadTo(560f, 367f, 536.5f, 343.5f)
                quadTo(513f, 320f, 480f, 320f)
                quadTo(447f, 320f, 423.5f, 343.5f)
                quadTo(400f, 367f, 400f, 400f)
                lineTo(400f, 440f)
                lineTo(390f, 440f)
                quadTo(377.25f, 440f, 368.63f, 448.62f)
                quadTo(360f, 457.25f, 360f, 470f)
                lineTo(360f, 610f)
                quadTo(360f, 622.75f, 368.63f, 631.37f)
                quadTo(377.25f, 640f, 390f, 640f)
                close()
                moveTo(430f, 440f)
                lineTo(430f, 400f)
                quadTo(430f, 380f, 445f, 366.5f)
                quadTo(460f, 353f, 480f, 353f)
                quadTo(500f, 353f, 515f, 366.51f)
                quadTo(530f, 380.03f, 530f, 400f)
                lineTo(530f, 440f)
                lineTo(430f, 440f)
                close()
            }
        }.build()
        return _MobileLockLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _MobileLockLandscape: ImageVector? = null

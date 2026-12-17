package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShieldLock: ImageVector
    get() {
        if (_ShieldLock != null) {
            return _ShieldLock!!
        }
        _ShieldLock = ImageVector.Builder(
            name = "ShieldLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 640f)
                lineTo(570f, 640f)
                quadTo(583f, 640f, 591.5f, 631.5f)
                quadTo(600f, 623f, 600f, 610f)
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
                moveTo(470.5f, 875f)
                quadTo(466f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494f, 874f, 489.5f, 875f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(475f, 876f, 470.5f, 875f)
                close()
            }
        }.build()
        return _ShieldLock!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLock: ImageVector? = null

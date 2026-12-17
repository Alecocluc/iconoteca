package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileLockLandscape: ImageVector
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
                moveTo(360f, 640f)
                lineTo(600f, 640f)
                lineTo(600f, 440f)
                lineTo(560f, 440f)
                lineTo(560f, 400f)
                quadTo(560f, 367f, 536.5f, 343.5f)
                quadTo(513f, 320f, 480f, 320f)
                quadTo(447f, 320f, 423.5f, 343.5f)
                quadTo(400f, 367f, 400f, 400f)
                lineTo(400f, 440f)
                lineTo(360f, 440f)
                lineTo(360f, 640f)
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
                moveTo(40f, 760f)
                lineTo(40f, 202f)
                lineTo(250f, 202f)
                lineTo(250f, 160f)
                lineTo(423f, 160f)
                lineTo(423f, 202f)
                lineTo(920f, 202f)
                lineTo(920f, 760f)
                lineTo(40f, 760f)
                close()
                moveTo(860f, 700f)
                lineTo(860f, 262f)
                lineTo(100f, 262f)
                lineTo(100f, 700f)
                lineTo(860f, 700f)
                close()
                moveTo(100f, 700f)
                lineTo(100f, 262f)
                lineTo(100f, 700f)
                close()
            }
        }.build()
        return _MobileLockLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _MobileLockLandscape: ImageVector? = null

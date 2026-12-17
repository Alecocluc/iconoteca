package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MimoDisconnect: ImageVector
    get() {
        if (_MimoDisconnect != null) {
            return _MimoDisconnect!!
        }
        _MimoDisconnect = ImageVector.Builder(
            name = "MimoDisconnect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 120f)
                lineTo(140f, 206f)
                lineTo(49f, 115f)
                quadTo(40f, 106f, 40.5f, 93.5f)
                quadTo(41f, 81f, 50f, 72f)
                quadTo(59f, 63f, 71f, 63f)
                quadTo(83f, 63f, 92f, 72f)
                lineTo(840f, 819f)
                quadTo(849f, 828f, 848.5f, 840.5f)
                quadTo(848f, 853f, 839f, 862f)
                quadTo(830f, 871f, 818f, 871f)
                quadTo(806f, 871f, 797f, 862f)
                lineTo(655f, 720f)
                lineTo(652f, 720f)
                lineTo(691f, 758f)
                quadTo(696f, 763f, 698f, 768.5f)
                quadTo(700f, 774f, 700f, 780f)
                lineTo(700f, 810f)
                quadTo(700f, 823f, 691.5f, 831.5f)
                quadTo(683f, 840f, 670f, 840f)
                lineTo(290f, 840f)
                quadTo(277f, 840f, 268.5f, 831.5f)
                quadTo(260f, 823f, 260f, 810f)
                lineTo(260f, 779f)
                quadTo(260f, 773f, 262f, 768f)
                quadTo(264f, 763f, 269f, 758f)
                lineTo(307f, 720f)
                lineTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98.5f, 138f)
                quadTo(117f, 120f, 140f, 120f)
                close()
                moveTo(821f, 120f)
                quadTo(844f, 120f, 862.5f, 138.5f)
                quadTo(881f, 157f, 881f, 180f)
                lineTo(881f, 703f)
                quadTo(881f, 723f, 862.5f, 730.5f)
                quadTo(844f, 738f, 830f, 724f)
                lineTo(276f, 171f)
                quadTo(262f, 157f, 270f, 138.5f)
                quadTo(278f, 120f, 298f, 120f)
                lineTo(821f, 120f)
                close()
            }
        }.build()
        return _MimoDisconnect!!
    }

@Suppress("ObjectPropertyName")
private var _MimoDisconnect: ImageVector? = null

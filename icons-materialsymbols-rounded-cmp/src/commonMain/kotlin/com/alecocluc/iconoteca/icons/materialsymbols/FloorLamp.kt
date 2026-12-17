package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FloorLamp: ImageVector
    get() {
        if (_FloorLamp != null) {
            return _FloorLamp!!
        }
        _FloorLamp = ImageVector.Builder(
            name = "FloorLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(459.5f, 751.37f)
                quadTo(451f, 742.75f, 451f, 730f)
                lineTo(451f, 440f)
                lineTo(228f, 440f)
                quadTo(212.55f, 440f, 203.27f, 427.5f)
                quadTo(194f, 415f, 199f, 401f)
                lineTo(285f, 122f)
                quadTo(291.11f, 103.25f, 307.13f, 91.62f)
                quadTo(323.16f, 80f, 343f, 80f)
                lineTo(619f, 80f)
                quadTo(638.84f, 80f, 654.87f, 91.62f)
                quadTo(670.89f, 103.25f, 677f, 122f)
                lineTo(763f, 401f)
                quadTo(768f, 415f, 758.73f, 427.5f)
                quadTo(749.45f, 440f, 734f, 440f)
                lineTo(511f, 440f)
                lineTo(511f, 730f)
                quadTo(511f, 742.75f, 502.32f, 751.37f)
                quadTo(493.65f, 760f, 480.82f, 760f)
                quadTo(468f, 760f, 459.5f, 751.37f)
                close()
                moveTo(268f, 380f)
                lineTo(694f, 380f)
                lineTo(620f, 140f)
                lineTo(342f, 140f)
                lineTo(268f, 380f)
                close()
                moveTo(361f, 880f)
                quadTo(348.25f, 880f, 339.63f, 871.32f)
                quadTo(331f, 862.65f, 331f, 849.82f)
                quadTo(331f, 837f, 339.63f, 828.5f)
                quadTo(348.25f, 820f, 361f, 820f)
                lineTo(601f, 820f)
                quadTo(613.75f, 820f, 622.38f, 828.68f)
                quadTo(631f, 837.35f, 631f, 850.18f)
                quadTo(631f, 863f, 622.38f, 871.5f)
                quadTo(613.75f, 880f, 601f, 880f)
                lineTo(361f, 880f)
                close()
                moveTo(481f, 260f)
                close()
            }
        }.build()
        return _FloorLamp!!
    }

@Suppress("ObjectPropertyName")
private var _FloorLamp: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetSettings: ImageVector
    get() {
        if (_ResetSettings != null) {
            return _ResetSettings!!
        }
        _ResetSettings = ImageVector.Builder(
            name = "ResetSettings",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 616f)
                lineTo(480f, 556f)
                lineTo(660f, 556f)
                lineTo(660f, 616f)
                lineTo(480f, 616f)
                close()
                moveTo(560f, 840f)
                lineTo(560f, 786f)
                lineTo(480f, 786f)
                lineTo(480f, 726f)
                lineTo(560f, 726f)
                lineTo(560f, 672f)
                lineTo(620f, 672f)
                lineTo(620f, 840f)
                lineTo(560f, 840f)
                close()
                moveTo(660f, 786f)
                lineTo(660f, 726f)
                lineTo(840f, 726f)
                lineTo(840f, 786f)
                lineTo(660f, 786f)
                close()
                moveTo(700f, 671f)
                lineTo(700f, 502f)
                lineTo(760f, 502f)
                lineTo(760f, 556f)
                lineTo(840f, 556f)
                lineTo(840f, 616f)
                lineTo(760f, 616f)
                lineTo(760f, 671f)
                lineTo(700f, 671f)
                close()
                moveTo(835f, 420f)
                lineTo(773f, 420f)
                quadTo(750f, 318f, 669f, 249f)
                quadTo(588f, 180f, 480f, 180f)
                quadTo(354.64f, 180f, 267.32f, 267.32f)
                quadTo(180f, 354.64f, 180f, 480f)
                quadTo(180f, 561f, 218.5f, 627.5f)
                quadTo(257f, 694f, 320f, 734f)
                lineTo(320f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(281f, 780f)
                quadTo(208f, 732f, 164f, 653f)
                quadTo(120f, 574f, 120f, 480f)
                quadTo(120f, 405f, 148.5f, 339.5f)
                quadTo(177f, 274f, 225.5f, 225.5f)
                quadTo(274f, 177f, 339.5f, 148.5f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(614f, 120f, 713.5f, 206f)
                quadTo(813f, 292f, 835f, 420f)
                close()
            }
        }.build()
        return _ResetSettings!!
    }

@Suppress("ObjectPropertyName")
private var _ResetSettings: ImageVector? = null

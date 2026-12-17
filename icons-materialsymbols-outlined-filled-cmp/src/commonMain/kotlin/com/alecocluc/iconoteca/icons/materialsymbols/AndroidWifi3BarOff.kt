package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidWifi3BarOff: ImageVector
    get() {
        if (_AndroidWifi3BarOff != null) {
            return _AndroidWifi3BarOff!!
        }
        _AndroidWifi3BarOff = ImageVector.Builder(
            name = "AndroidWifi3BarOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(284f, 587f)
                lineTo(213f, 515f)
                quadTo(237f, 494f, 263.5f, 477.5f)
                quadTo(290f, 461f, 319f, 448f)
                lineTo(189f, 358f)
                quadTo(169f, 371f, 150f, 385f)
                quadTo(131f, 399f, 114f, 415f)
                lineTo(36f, 336f)
                quadTo(50f, 324f, 64f, 312.5f)
                quadTo(78f, 301f, 92f, 290f)
                lineTo(32f, 248f)
                lineTo(78f, 183f)
                lineTo(868f, 735f)
                lineTo(823f, 800f)
                lineTo(423f, 521f)
                quadTo(385f, 529f, 349.5f, 545f)
                quadTo(314f, 561f, 284f, 587f)
                close()
                moveTo(338f, 291f)
                lineTo(226f, 213f)
                quadTo(286f, 187f, 350f, 174f)
                quadTo(414f, 161f, 480f, 161f)
                quadTo(605f, 161f, 719f, 206f)
                quadTo(833f, 251f, 924f, 336f)
                lineTo(846f, 415f)
                quadTo(771f, 346f, 676.5f, 309f)
                quadTo(582f, 272f, 480f, 272f)
                quadTo(444f, 272f, 408.5f, 276.5f)
                quadTo(373f, 281f, 338f, 291f)
                close()
                moveTo(430.5f, 778.5f)
                quadTo(410f, 758f, 410f, 729f)
                quadTo(410f, 700f, 430.5f, 679.5f)
                quadTo(451f, 659f, 480f, 659f)
                quadTo(509f, 659f, 529.5f, 679.5f)
                quadTo(550f, 700f, 550f, 729f)
                quadTo(550f, 758f, 529.5f, 778.5f)
                quadTo(509f, 799f, 480f, 799f)
                quadTo(451f, 799f, 430.5f, 778.5f)
                close()
            }
        }.build()
        return _AndroidWifi3BarOff!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidWifi3BarOff: ImageVector? = null

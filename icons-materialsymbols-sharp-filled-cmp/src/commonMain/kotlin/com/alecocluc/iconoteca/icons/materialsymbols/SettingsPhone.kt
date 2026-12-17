package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SettingsPhone: ImageVector
    get() {
        if (_SettingsPhone != null) {
            return _SettingsPhone!!
        }
        _SettingsPhone = ImageVector.Builder(
            name = "SettingsPhone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428.5f, 423.5f)
                quadTo(417f, 412f, 417f, 395f)
                quadTo(417f, 378f, 428.5f, 366.5f)
                quadTo(440f, 355f, 457f, 355f)
                quadTo(474f, 355f, 485.5f, 366.5f)
                quadTo(497f, 378f, 497f, 395f)
                quadTo(497f, 412f, 485.5f, 423.5f)
                quadTo(474f, 435f, 457f, 435f)
                quadTo(440f, 435f, 428.5f, 423.5f)
                close()
                moveTo(632f, 435f)
                quadTo(615.42f, 435f, 603.21f, 423.5f)
                quadTo(591f, 412f, 591f, 395f)
                quadTo(591f, 378f, 603.21f, 366.5f)
                quadTo(615.42f, 355f, 632f, 355f)
                quadTo(649.42f, 355f, 662.21f, 366.5f)
                quadTo(675f, 378f, 675f, 395f)
                quadTo(675f, 412f, 662.21f, 423.5f)
                quadTo(649.42f, 435f, 632f, 435f)
                close()
                moveTo(809f, 435f)
                quadTo(791.58f, 435f, 778.79f, 423.5f)
                quadTo(766f, 412f, 766f, 395f)
                quadTo(766f, 378f, 778.79f, 366.5f)
                quadTo(791.58f, 355f, 809f, 355f)
                quadTo(825.58f, 355f, 837.79f, 366.5f)
                quadTo(850f, 378f, 850f, 395f)
                quadTo(850f, 412f, 837.79f, 423.5f)
                quadTo(825.58f, 435f, 809f, 435f)
                close()
                moveTo(780f, 840f)
                quadTo(672f, 840f, 555f, 783.5f)
                quadTo(438f, 727f, 335.5f, 625f)
                quadTo(233f, 523f, 176.5f, 406f)
                quadTo(120f, 289f, 120f, 180f)
                lineTo(120f, 120f)
                lineTo(335f, 120f)
                lineTo(375f, 309f)
                lineTo(258f, 428f)
                quadTo(286f, 473f, 315.5f, 511.5f)
                quadTo(345f, 550f, 377f, 582f)
                quadTo(413f, 618f, 454f, 649.5f)
                quadTo(495f, 681f, 542f, 707f)
                lineTo(659f, 586f)
                lineTo(840f, 625f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
            }
        }.build()
        return _SettingsPhone!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsPhone: ImageVector? = null

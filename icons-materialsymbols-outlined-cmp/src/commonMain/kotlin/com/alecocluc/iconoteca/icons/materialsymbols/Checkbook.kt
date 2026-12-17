package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Checkbook: ImageVector
    get() {
        if (_Checkbook != null) {
            return _Checkbook!!
        }
        _Checkbook = ImageVector.Builder(
            name = "Checkbook",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237f, 597f)
                lineTo(572f, 597f)
                lineTo(632f, 537f)
                lineTo(237f, 537f)
                lineTo(237f, 597f)
                close()
                moveTo(237f, 419f)
                lineTo(468f, 419f)
                lineTo(468f, 359f)
                lineTo(237f, 359f)
                lineTo(237f, 419f)
                close()
                moveTo(140f, 260f)
                lineTo(140f, 699f)
                lineTo(470f, 699f)
                lineTo(409f, 760f)
                lineTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 349f)
                lineTo(820f, 349f)
                lineTo(820f, 260f)
                lineTo(140f, 260f)
                close()
                moveTo(915f, 480f)
                quadTo(920f, 485f, 920f, 492.5f)
                quadTo(920f, 500f, 915f, 505f)
                lineTo(878f, 542f)
                lineTo(828f, 492f)
                lineTo(867f, 453f)
                quadTo(872f, 448f, 877.5f, 448f)
                quadTo(883f, 448f, 888f, 453f)
                lineTo(915f, 480f)
                close()
                moveTo(530f, 840f)
                lineTo(530f, 790f)
                lineTo(802f, 518f)
                lineTo(852f, 568f)
                lineTo(580f, 840f)
                lineTo(530f, 840f)
                close()
                moveTo(140f, 260f)
                lineTo(140f, 699f)
                lineTo(140f, 260f)
                close()
            }
        }.build()
        return _Checkbook!!
    }

@Suppress("ObjectPropertyName")
private var _Checkbook: ImageVector? = null

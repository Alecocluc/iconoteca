package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SignalWifiBad: ImageVector
    get() {
        if (_SignalWifiBad != null) {
            return _SignalWifiBad!!
        }
        _SignalWifiBad = ImageVector.Builder(
            name = "SignalWifiBad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(786f, 534f)
                quadTo(775f, 532f, 763.5f, 530.5f)
                quadTo(752f, 529f, 740f, 529f)
                quadTo(652f, 529f, 590.5f, 590.5f)
                quadTo(529f, 652f, 529f, 740f)
                quadTo(529f, 752f, 530.5f, 763.5f)
                quadTo(532f, 775f, 534f, 786f)
                lineTo(480f, 840f)
                close()
                moveTo(656f, 866f)
                lineTo(614f, 824f)
                lineTo(698f, 740f)
                lineTo(614f, 656f)
                lineTo(656f, 614f)
                lineTo(740f, 698f)
                lineTo(824f, 614f)
                lineTo(866f, 656f)
                lineTo(783f, 740f)
                lineTo(866f, 824f)
                lineTo(824f, 866f)
                lineTo(740f, 783f)
                lineTo(656f, 866f)
                close()
            }
        }.build()
        return _SignalWifiBad!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiBad: ImageVector? = null

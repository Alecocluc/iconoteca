package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SettingsEthernet: ImageVector
    get() {
        if (_SettingsEthernet != null) {
            return _SettingsEthernet!!
        }
        _SettingsEthernet = ImageVector.Builder(
            name = "SettingsEthernet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 720f)
                lineTo(638f, 678f)
                lineTo(834f, 480f)
                lineTo(638f, 282f)
                lineTo(680f, 240f)
                lineTo(920f, 480f)
                lineTo(680f, 720f)
                close()
                moveTo(280f, 720f)
                lineTo(40f, 480f)
                lineTo(280f, 240f)
                lineTo(322f, 282f)
                lineTo(126f, 480f)
                lineTo(322f, 678f)
                lineTo(280f, 720f)
                close()
                moveTo(295.5f, 504.5f)
                quadTo(285f, 494f, 285f, 480f)
                quadTo(285f, 466f, 295.5f, 455.5f)
                quadTo(306f, 445f, 320f, 445f)
                quadTo(334f, 445f, 344.5f, 455.5f)
                quadTo(355f, 466f, 355f, 480f)
                quadTo(355f, 494f, 344.5f, 504.5f)
                quadTo(334f, 515f, 320f, 515f)
                quadTo(306f, 515f, 295.5f, 504.5f)
                close()
                moveTo(455.5f, 504.5f)
                quadTo(445f, 494f, 445f, 480f)
                quadTo(445f, 466f, 455.5f, 455.5f)
                quadTo(466f, 445f, 480f, 445f)
                quadTo(494f, 445f, 504.5f, 455.5f)
                quadTo(515f, 466f, 515f, 480f)
                quadTo(515f, 494f, 504.5f, 504.5f)
                quadTo(494f, 515f, 480f, 515f)
                quadTo(466f, 515f, 455.5f, 504.5f)
                close()
                moveTo(615.5f, 504.5f)
                quadTo(605f, 494f, 605f, 480f)
                quadTo(605f, 466f, 615.5f, 455.5f)
                quadTo(626f, 445f, 640f, 445f)
                quadTo(654f, 445f, 664.5f, 455.5f)
                quadTo(675f, 466f, 675f, 480f)
                quadTo(675f, 494f, 664.5f, 504.5f)
                quadTo(654f, 515f, 640f, 515f)
                quadTo(626f, 515f, 615.5f, 504.5f)
                close()
            }
        }.build()
        return _SettingsEthernet!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsEthernet: ImageVector? = null

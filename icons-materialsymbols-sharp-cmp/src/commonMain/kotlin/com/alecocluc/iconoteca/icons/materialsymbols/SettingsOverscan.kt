package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SettingsOverscan: ImageVector
    get() {
        if (_SettingsOverscan != null) {
            return _SettingsOverscan!!
        }
        _SettingsOverscan = ImageVector.Builder(
            name = "SettingsOverscan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(263f, 554f)
                lineTo(263f, 406f)
                lineTo(188f, 480f)
                lineTo(263f, 554f)
                close()
                moveTo(480f, 691f)
                lineTo(554f, 616f)
                lineTo(407f, 616f)
                lineTo(480f, 691f)
                close()
                moveTo(407f, 344f)
                lineTo(554f, 344f)
                lineTo(480f, 270f)
                lineTo(407f, 344f)
                close()
                moveTo(699f, 555f)
                lineTo(773f, 481f)
                lineTo(699f, 406f)
                lineTo(699f, 555f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _SettingsOverscan!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsOverscan: ImageVector? = null

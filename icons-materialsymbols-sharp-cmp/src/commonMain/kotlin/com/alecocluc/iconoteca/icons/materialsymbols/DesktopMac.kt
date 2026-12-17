package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DesktopMac: ImageVector
    get() {
        if (_DesktopMac != null) {
            return _DesktopMac!!
        }
        _DesktopMac = ImageVector.Builder(
            name = "DesktopMac",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(336f, 840f)
                lineTo(336f, 805f)
                lineTo(420f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 720f)
                lineTo(540f, 720f)
                lineTo(624f, 805f)
                lineTo(624f, 840f)
                lineTo(336f, 840f)
                close()
                moveTo(140f, 564f)
                lineTo(820f, 564f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 564f)
                close()
                moveTo(140f, 564f)
                lineTo(140f, 180f)
                lineTo(140f, 564f)
                close()
            }
        }.build()
        return _DesktopMac!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopMac: ImageVector? = null

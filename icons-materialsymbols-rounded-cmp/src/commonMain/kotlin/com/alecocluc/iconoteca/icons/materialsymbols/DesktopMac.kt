package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DesktopMac: ImageVector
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
                moveTo(420f, 720f)
                lineTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(540f, 720f)
                lineTo(619f, 800f)
                quadTo(620f, 801f, 624f, 812.25f)
                lineTo(624f, 823.5f)
                quadTo(624f, 831f, 619.5f, 835.5f)
                quadTo(615f, 840f, 607f, 840f)
                lineTo(348.42f, 840f)
                quadTo(343f, 840f, 339.5f, 836.47f)
                quadTo(336f, 832.94f, 336f, 827.65f)
                lineTo(336f, 810f)
                quadTo(336f, 809f, 340f, 801f)
                lineTo(420f, 720f)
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

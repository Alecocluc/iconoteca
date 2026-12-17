package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LightMode: ImageVector
    get() {
        if (_LightMode != null) {
            return _LightMode!!
        }
        _LightMode = ImageVector.Builder(
            name = "LightMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(579f, 579f)
                quadTo(620f, 538f, 620f, 480f)
                quadTo(620f, 422f, 579f, 381f)
                quadTo(538f, 340f, 480f, 340f)
                quadTo(422f, 340f, 381f, 381f)
                quadTo(340f, 422f, 340f, 480f)
                quadTo(340f, 538f, 381f, 579f)
                quadTo(422f, 620f, 480f, 620f)
                quadTo(538f, 620f, 579f, 579f)
                close()
                moveTo(338.5f, 621.5f)
                quadTo(280f, 563f, 280f, 480f)
                quadTo(280f, 397f, 338.5f, 338.5f)
                quadTo(397f, 280f, 480f, 280f)
                quadTo(563f, 280f, 621.5f, 338.5f)
                quadTo(680f, 397f, 680f, 480f)
                quadTo(680f, 563f, 621.5f, 621.5f)
                quadTo(563f, 680f, 480f, 680f)
                quadTo(397f, 680f, 338.5f, 621.5f)
                close()
                moveTo(200f, 510f)
                lineTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(200f, 450f)
                lineTo(200f, 510f)
                close()
                moveTo(920f, 510f)
                lineTo(760f, 510f)
                lineTo(760f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                close()
                moveTo(450f, 200f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 200f)
                lineTo(450f, 200f)
                close()
                moveTo(450f, 920f)
                lineTo(450f, 760f)
                lineTo(510f, 760f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
                moveTo(262f, 302f)
                lineTo(162f, 205f)
                lineTo(205f, 161f)
                lineTo(301f, 261f)
                lineTo(262f, 302f)
                close()
                moveTo(756f, 798f)
                lineTo(658f, 698f)
                lineTo(699f, 657f)
                lineTo(798f, 755f)
                lineTo(756f, 798f)
                close()
                moveTo(657f, 261f)
                lineTo(755f, 162f)
                lineTo(799f, 204f)
                lineTo(700f, 302f)
                lineTo(657f, 261f)
                close()
                moveTo(162f, 755f)
                lineTo(261f, 657f)
                lineTo(303f, 699f)
                lineTo(205f, 798f)
                lineTo(162f, 755f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _LightMode!!
    }

@Suppress("ObjectPropertyName")
private var _LightMode: ImageVector? = null

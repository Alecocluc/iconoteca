package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DesktopWindows: ImageVector
    get() {
        if (_DesktopWindows != null) {
            return _DesktopWindows!!
        }
        _DesktopWindows = ImageVector.Builder(
            name = "DesktopWindows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(335f, 840f)
                lineTo(335f, 780f)
                lineTo(421f, 780f)
                lineTo(421f, 680f)
                lineTo(141f, 680f)
                quadTo(117f, 680f, 99f, 662f)
                quadTo(81f, 644f, 81f, 620f)
                lineTo(81f, 180f)
                quadTo(81f, 156f, 99f, 138f)
                quadTo(117f, 120f, 141f, 120f)
                lineTo(821f, 120f)
                quadTo(845f, 120f, 863f, 138f)
                quadTo(881f, 156f, 881f, 180f)
                lineTo(881f, 620f)
                quadTo(881f, 644f, 863f, 662f)
                quadTo(845f, 680f, 821f, 680f)
                lineTo(541f, 680f)
                lineTo(541f, 780f)
                lineTo(627f, 780f)
                lineTo(627f, 840f)
                lineTo(335f, 840f)
                close()
            }
        }.build()
        return _DesktopWindows!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopWindows: ImageVector? = null

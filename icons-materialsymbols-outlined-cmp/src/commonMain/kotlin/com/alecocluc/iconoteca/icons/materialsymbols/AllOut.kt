package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AllOut: ImageVector
    get() {
        if (_AllOut != null) {
            return _AllOut!!
        }
        _AllOut = ImageVector.Builder(
            name = "AllOut",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 665f)
                lineTo(180f, 665f)
                lineTo(180f, 780f)
                lineTo(295f, 780f)
                lineTo(295f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(665f, 840f)
                lineTo(665f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 665f)
                lineTo(840f, 665f)
                lineTo(840f, 840f)
                lineTo(665f, 840f)
                close()
                moveTo(267.5f, 692.5f)
                quadTo(180f, 605f, 180f, 480f)
                quadTo(180f, 355f, 267.5f, 267.5f)
                quadTo(355f, 180f, 480f, 180f)
                quadTo(605f, 180f, 692.5f, 267.5f)
                quadTo(780f, 355f, 780f, 480f)
                quadTo(780f, 605f, 692.5f, 692.5f)
                quadTo(605f, 780f, 480f, 780f)
                quadTo(355f, 780f, 267.5f, 692.5f)
                close()
                moveTo(480f, 720f)
                quadTo(579.6f, 720f, 649.8f, 649.8f)
                quadTo(720f, 579.6f, 720f, 480f)
                quadTo(720f, 380.4f, 649.8f, 310.2f)
                quadTo(579.6f, 240f, 480f, 240f)
                quadTo(380.4f, 240f, 310.2f, 310.2f)
                quadTo(240f, 380.4f, 240f, 480f)
                quadTo(240f, 579.6f, 310.2f, 649.8f)
                quadTo(380.4f, 720f, 480f, 720f)
                close()
                moveTo(120f, 295f)
                lineTo(120f, 120f)
                lineTo(295f, 120f)
                lineTo(295f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 295f)
                lineTo(120f, 295f)
                close()
                moveTo(780f, 295f)
                lineTo(780f, 180f)
                lineTo(665f, 180f)
                lineTo(665f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 295f)
                lineTo(780f, 295f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _AllOut!!
    }

@Suppress("ObjectPropertyName")
private var _AllOut: ImageVector? = null

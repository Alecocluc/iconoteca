package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FactCheck: ImageVector
    get() {
        if (_FactCheck != null) {
            return _FactCheck!!
        }
        _FactCheck = ImageVector.Builder(
            name = "FactCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 840f)
                quadTo(108f, 840f, 90f, 822f)
                quadTo(72f, 804f, 72f, 780f)
                lineTo(72f, 180f)
                quadTo(72f, 156f, 90f, 138f)
                quadTo(108f, 120f, 132f, 120f)
                lineTo(828f, 120f)
                quadTo(852f, 120f, 870f, 138f)
                quadTo(888f, 156f, 888f, 180f)
                lineTo(888f, 780f)
                quadTo(888f, 804f, 870f, 822f)
                quadTo(852f, 840f, 828f, 840f)
                lineTo(132f, 840f)
                close()
                moveTo(132f, 780f)
                lineTo(828f, 780f)
                lineTo(828f, 180f)
                lineTo(132f, 180f)
                lineTo(132f, 780f)
                close()
                moveTo(200f, 680f)
                lineTo(400f, 680f)
                lineTo(400f, 600f)
                lineTo(200f, 600f)
                lineTo(200f, 680f)
                close()
                moveTo(582f, 600f)
                lineTo(780f, 402f)
                lineTo(723f, 345f)
                lineTo(582f, 487f)
                lineTo(525f, 430f)
                lineTo(469f, 487f)
                lineTo(582f, 600f)
                close()
                moveTo(200f, 520f)
                lineTo(400f, 520f)
                lineTo(400f, 440f)
                lineTo(200f, 440f)
                lineTo(200f, 520f)
                close()
                moveTo(200f, 360f)
                lineTo(400f, 360f)
                lineTo(400f, 280f)
                lineTo(200f, 280f)
                lineTo(200f, 360f)
                close()
                moveTo(132f, 780f)
                lineTo(132f, 180f)
                lineTo(132f, 780f)
                close()
            }
        }.build()
        return _FactCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FactCheck: ImageVector? = null

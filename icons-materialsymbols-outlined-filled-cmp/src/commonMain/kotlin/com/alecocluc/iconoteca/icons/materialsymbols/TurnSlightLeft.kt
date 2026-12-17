package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TurnSlightLeft: ImageVector
    get() {
        if (_TurnSlightLeft != null) {
            return _TurnSlightLeft!!
        }
        _TurnSlightLeft = ImageVector.Builder(
            name = "TurnSlightLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(540f, 800f)
                lineTo(540f, 502f)
                lineTo(300f, 262f)
                lineTo(300f, 389f)
                lineTo(240f, 389f)
                lineTo(240f, 160f)
                lineTo(469f, 160f)
                lineTo(469f, 220f)
                lineTo(342f, 220f)
                lineTo(582f, 460f)
                quadTo(590f, 468f, 595f, 478.96f)
                quadTo(600f, 489.91f, 600f, 502f)
                lineTo(600f, 800f)
                lineTo(540f, 800f)
                close()
            }
        }.build()
        return _TurnSlightLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSlightLeft: ImageVector? = null

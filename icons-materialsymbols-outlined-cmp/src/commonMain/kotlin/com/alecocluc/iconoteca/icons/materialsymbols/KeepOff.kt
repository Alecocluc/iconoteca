package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.KeepOff: ImageVector
    get() {
        if (_KeepOff != null) {
            return _KeepOff!!
        }
        _KeepOff = ImageVector.Builder(
            name = "KeepOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(664f, 120f)
                lineTo(664f, 180f)
                lineTo(634f, 180f)
                lineTo(634f, 574f)
                lineTo(574f, 514f)
                lineTo(574f, 180f)
                lineTo(380f, 180f)
                lineTo(380f, 320f)
                lineTo(320f, 260f)
                lineTo(320f, 180f)
                lineTo(290f, 180f)
                lineTo(290f, 120f)
                lineTo(664f, 120f)
                close()
                moveTo(480f, 920f)
                lineTo(450f, 890f)
                lineTo(450f, 649f)
                lineTo(240f, 649f)
                lineTo(240f, 589f)
                lineTo(320f, 512f)
                lineTo(320f, 428f)
                lineTo(55f, 163f)
                lineTo(97f, 121f)
                lineTo(846f, 871f)
                lineTo(804f, 913f)
                lineTo(540f, 649f)
                lineTo(510f, 649f)
                lineTo(510f, 890f)
                lineTo(480f, 920f)
                close()
                moveTo(321f, 589f)
                lineTo(480f, 589f)
                lineTo(380f, 489f)
                lineTo(380f, 534f)
                lineTo(321f, 589f)
                close()
                moveTo(477f, 417f)
                close()
                moveTo(380f, 489f)
                close()
            }
        }.build()
        return _KeepOff!!
    }

@Suppress("ObjectPropertyName")
private var _KeepOff: ImageVector? = null

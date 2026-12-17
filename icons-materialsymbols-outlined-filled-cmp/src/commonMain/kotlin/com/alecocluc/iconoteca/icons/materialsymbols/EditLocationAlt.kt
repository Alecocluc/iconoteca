package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EditLocationAlt: ImageVector
    get() {
        if (_EditLocationAlt != null) {
            return _EditLocationAlt!!
        }
        _EditLocationAlt = ImageVector.Builder(
            name = "EditLocationAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(519f, 80f, 556f, 89f)
                quadTo(593f, 98f, 627f, 115f)
                lineTo(402f, 340f)
                lineTo(402f, 481f)
                lineTo(543f, 481f)
                lineTo(767f, 257f)
                quadTo(783f, 290f, 791.5f, 328f)
                quadTo(800f, 366f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
                moveTo(462f, 421f)
                lineTo(462f, 365f)
                lineTo(712f, 115f)
                lineTo(768f, 171f)
                lineTo(518f, 421f)
                lineTo(462f, 421f)
                close()
                moveTo(800f, 139f)
                lineTo(744f, 83f)
                lineTo(774f, 53f)
                quadTo(782f, 45f, 793f, 45f)
                quadTo(804f, 45f, 812f, 53f)
                lineTo(830f, 71f)
                quadTo(838f, 79f, 838f, 90f)
                quadTo(838f, 101f, 830f, 109f)
                lineTo(800f, 139f)
                close()
            }
        }.build()
        return _EditLocationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _EditLocationAlt: ImageVector? = null

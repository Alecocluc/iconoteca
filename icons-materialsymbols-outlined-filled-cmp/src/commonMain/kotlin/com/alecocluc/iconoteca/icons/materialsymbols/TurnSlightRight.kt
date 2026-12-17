package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TurnSlightRight: ImageVector
    get() {
        if (_TurnSlightRight != null) {
            return _TurnSlightRight!!
        }
        _TurnSlightRight = ImageVector.Builder(
            name = "TurnSlightRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 800f)
                lineTo(360f, 502f)
                quadTo(360f, 489.91f, 365f, 478.96f)
                quadTo(370f, 468f, 378f, 460f)
                lineTo(618f, 220f)
                lineTo(491f, 220f)
                lineTo(491f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 389f)
                lineTo(660f, 389f)
                lineTo(660f, 262f)
                lineTo(420f, 502f)
                lineTo(420f, 800f)
                lineTo(360f, 800f)
                close()
            }
        }.build()
        return _TurnSlightRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSlightRight: ImageVector? = null

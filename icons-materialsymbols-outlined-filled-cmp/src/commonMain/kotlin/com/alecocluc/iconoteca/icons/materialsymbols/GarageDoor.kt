package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GarageDoor: ImageVector
    get() {
        if (_GarageDoor != null) {
            return _GarageDoor!!
        }
        _GarageDoor = ImageVector.Builder(
            name = "GarageDoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 802f)
                lineTo(160f, 388f)
                lineTo(59f, 388f)
                lineTo(480f, 82f)
                lineTo(900f, 388f)
                lineTo(800f, 388f)
                lineTo(800f, 802f)
                lineTo(160f, 802f)
                close()
                moveTo(325f, 742f)
                lineTo(635f, 742f)
                lineTo(635f, 682f)
                lineTo(325f, 682f)
                lineTo(325f, 742f)
                close()
                moveTo(325f, 622f)
                lineTo(635f, 622f)
                lineTo(635f, 562f)
                lineTo(325f, 562f)
                lineTo(325f, 622f)
                close()
                moveTo(325f, 502f)
                lineTo(635f, 502f)
                lineTo(635f, 442f)
                lineTo(325f, 442f)
                lineTo(325f, 502f)
                close()
                moveTo(480f, 305f)
                quadTo(492f, 305f, 501f, 296f)
                quadTo(510f, 287f, 510f, 274.5f)
                quadTo(510f, 262f, 501f, 253.5f)
                quadTo(492f, 245f, 479.5f, 245f)
                quadTo(467f, 245f, 458.5f, 253.62f)
                quadTo(450f, 262.25f, 450f, 275f)
                quadTo(450f, 287f, 458.63f, 296f)
                quadTo(467.25f, 305f, 480f, 305f)
                close()
            }
        }.build()
        return _GarageDoor!!
    }

@Suppress("ObjectPropertyName")
private var _GarageDoor: ImageVector? = null

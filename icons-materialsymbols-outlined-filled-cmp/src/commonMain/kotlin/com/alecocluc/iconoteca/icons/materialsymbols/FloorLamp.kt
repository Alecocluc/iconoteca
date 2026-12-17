package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FloorLamp: ImageVector
    get() {
        if (_FloorLamp != null) {
            return _FloorLamp!!
        }
        _FloorLamp = ImageVector.Builder(
            name = "FloorLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 760f)
                lineTo(451f, 440f)
                lineTo(228f, 440f)
                quadTo(213f, 440f, 203.5f, 427.5f)
                quadTo(194f, 415f, 199f, 401f)
                lineTo(285f, 122f)
                quadTo(291f, 103f, 307f, 91.5f)
                quadTo(323f, 80f, 343f, 80f)
                lineTo(619f, 80f)
                quadTo(639f, 80f, 655f, 91.5f)
                quadTo(671f, 103f, 677f, 122f)
                lineTo(763f, 401f)
                quadTo(768f, 415f, 758.5f, 427.5f)
                quadTo(749f, 440f, 734f, 440f)
                lineTo(511f, 440f)
                lineTo(511f, 760f)
                lineTo(451f, 760f)
                close()
                moveTo(331f, 880f)
                lineTo(331f, 820f)
                lineTo(631f, 820f)
                lineTo(631f, 880f)
                lineTo(331f, 880f)
                close()
            }
        }.build()
        return _FloorLamp!!
    }

@Suppress("ObjectPropertyName")
private var _FloorLamp: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RoomService: ImageVector
    get() {
        if (_RoomService != null) {
            return _RoomService!!
        }
        _RoomService = ImageVector.Builder(
            name = "RoomService",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 700f)
                lineTo(880f, 700f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(110f, 640f)
                lineTo(110f, 623f)
                quadTo(110f, 468f, 198.5f, 373f)
                quadTo(287f, 278f, 420f, 250f)
                lineTo(420f, 160f)
                lineTo(540f, 160f)
                lineTo(540f, 250f)
                quadTo(673f, 278f, 761.5f, 373f)
                quadTo(850f, 468f, 850f, 623f)
                lineTo(850f, 640f)
                lineTo(110f, 640f)
                close()
            }
        }.build()
        return _RoomService!!
    }

@Suppress("ObjectPropertyName")
private var _RoomService: ImageVector? = null

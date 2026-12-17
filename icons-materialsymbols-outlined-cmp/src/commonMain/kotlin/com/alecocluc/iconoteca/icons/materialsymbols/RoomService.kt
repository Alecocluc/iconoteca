package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RoomService: ImageVector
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
                lineTo(420f, 220f)
                quadTo(420f, 194f, 437f, 177f)
                quadTo(454f, 160f, 480f, 160f)
                quadTo(506f, 160f, 523f, 177f)
                quadTo(540f, 194f, 540f, 220f)
                lineTo(540f, 250f)
                quadTo(673f, 278f, 761.5f, 373f)
                quadTo(850f, 468f, 850f, 623f)
                lineTo(850f, 640f)
                lineTo(110f, 640f)
                close()
                moveTo(173f, 580f)
                lineTo(787f, 580f)
                quadTo(773f, 452f, 684.5f, 379.5f)
                quadTo(596f, 307f, 479f, 307f)
                quadTo(362f, 307f, 274.5f, 379.5f)
                quadTo(187f, 452f, 173f, 580f)
                close()
                moveTo(480f, 580f)
                close()
            }
        }.build()
        return _RoomService!!
    }

@Suppress("ObjectPropertyName")
private var _RoomService: ImageVector? = null

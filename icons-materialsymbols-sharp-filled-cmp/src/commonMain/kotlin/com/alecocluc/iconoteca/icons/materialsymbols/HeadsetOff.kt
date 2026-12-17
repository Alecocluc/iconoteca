package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HeadsetOff: ImageVector
    get() {
        if (_HeadsetOff != null) {
            return _HeadsetOff!!
        }
        _HeadsetOff = ImageVector.Builder(
            name = "HeadsetOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(824f, 752f)
                lineTo(616f, 544f)
                lineTo(616f, 505f)
                lineTo(764f, 505f)
                lineTo(764f, 437f)
                quadTo(764f, 313f, 677f, 223.5f)
                quadTo(590f, 134f, 466f, 134f)
                quadTo(415f, 134f, 365.5f, 152f)
                quadTo(316f, 170f, 276f, 204f)
                lineTo(232f, 160f)
                quadTo(277f, 122f, 337f, 98f)
                quadTo(397f, 74f, 466f, 74f)
                quadTo(541f, 74f, 606.5f, 102.5f)
                quadTo(672f, 131f, 720f, 180.5f)
                quadTo(768f, 230f, 796f, 296f)
                quadTo(824f, 362f, 824f, 437f)
                lineTo(824f, 752f)
                close()
                moveTo(838f, 937f)
                lineTo(816f, 915f)
                lineTo(466f, 915f)
                lineTo(466f, 855f)
                lineTo(756f, 855f)
                lineTo(702f, 801f)
                lineTo(616f, 801f)
                lineTo(616f, 715f)
                lineTo(200f, 299f)
                quadTo(183f, 327f, 173.5f, 364f)
                quadTo(164f, 401f, 164f, 437f)
                lineTo(164f, 505f)
                lineTo(312f, 505f)
                lineTo(312f, 801f)
                lineTo(104f, 801f)
                lineTo(104f, 437f)
                quadTo(104f, 384f, 117.5f, 336.5f)
                quadTo(131f, 289f, 154f, 253f)
                lineTo(24f, 123f)
                lineTo(67f, 80f)
                lineTo(881f, 894f)
                lineTo(838f, 937f)
                close()
            }
        }.build()
        return _HeadsetOff!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetOff: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HangoutVideoOff: ImageVector
    get() {
        if (_HangoutVideoOff != null) {
            return _HangoutVideoOff!!
        }
        _HangoutVideoOff = ImageVector.Builder(
            name = "HangoutVideoOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 321f)
                lineTo(568f, 321f)
                lineTo(568f, 489f)
                lineTo(400f, 321f)
                close()
                moveTo(545f, 466f)
                lineTo(724f, 324f)
                lineTo(724f, 645f)
                lineTo(545f, 466f)
                close()
                moveTo(865f, 783f)
                quadTo(874f, 775f, 881f, 763f)
                quadTo(888f, 751f, 888f, 731f)
                lineTo(888f, 224f)
                quadTo(888f, 200f, 870f, 182f)
                quadTo(852f, 164f, 828f, 164f)
                lineTo(243f, 164f)
                lineTo(303f, 224f)
                lineTo(828f, 224f)
                lineTo(828f, 746f)
                lineTo(865f, 783f)
                close()
                moveTo(161f, 164f)
                lineTo(221f, 224f)
                lineTo(152f, 224f)
                lineTo(152f, 731f)
                lineTo(643f, 731f)
                lineTo(543f, 631f)
                lineTo(257f, 631f)
                lineTo(257f, 345f)
                lineTo(38f, 127f)
                lineTo(81f, 84f)
                lineTo(886f, 889f)
                lineTo(843f, 932f)
                lineTo(702f, 791f)
                lineTo(152f, 791f)
                quadTo(128f, 791f, 110f, 773f)
                quadTo(92f, 755f, 92f, 731f)
                lineTo(92f, 224f)
                quadTo(92f, 200f, 110f, 182f)
                quadTo(128f, 164f, 152f, 164f)
                lineTo(161f, 164f)
                close()
                moveTo(567f, 488f)
                close()
                moveTo(399f, 487f)
                close()
            }
        }.build()
        return _HangoutVideoOff!!
    }

@Suppress("ObjectPropertyName")
private var _HangoutVideoOff: ImageVector? = null

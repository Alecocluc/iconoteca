package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CheckBox: ImageVector
    get() {
        if (_CheckBox != null) {
            return _CheckBox!!
        }
        _CheckBox = ImageVector.Builder(
            name = "CheckBox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(419f, 553f)
                lineTo(321f, 455f)
                quadTo(312f, 446f, 299.5f, 446.5f)
                quadTo(287f, 447f, 278f, 456f)
                quadTo(269f, 465f, 269f, 477.5f)
                quadTo(269f, 490f, 278f, 499f)
                lineTo(398f, 618f)
                quadTo(407f, 627f, 419f, 627f)
                quadTo(431f, 627f, 440f, 618f)
                lineTo(687f, 371f)
                quadTo(696f, 362f, 696f, 349.5f)
                quadTo(696f, 337f, 687f, 328f)
                quadTo(678f, 319f, 665.5f, 319f)
                quadTo(653f, 319f, 644f, 328f)
                lineTo(419f, 553f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _CheckBox!!
    }

@Suppress("ObjectPropertyName")
private var _CheckBox: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Key: ImageVector
    get() {
        if (_Key != null) {
            return _Key!!
        }
        _Key = ImageVector.Builder(
            name = "Key",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(371.5f, 571.5f)
                quadTo(409f, 534f, 409f, 480f)
                quadTo(409f, 426f, 371.5f, 388.5f)
                quadTo(334f, 351f, 280f, 351f)
                quadTo(226f, 351f, 188.5f, 388.5f)
                quadTo(151f, 426f, 151f, 480f)
                quadTo(151f, 534f, 188.5f, 571.5f)
                quadTo(226f, 609f, 280f, 609f)
                quadTo(334f, 609f, 371.5f, 571.5f)
                close()
                moveTo(280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                quadTo(365f, 240f, 422.5f, 286.5f)
                quadTo(480f, 333f, 503f, 405f)
                lineTo(847f, 405f)
                lineTo(920f, 478f)
                lineTo(793f, 624f)
                lineTo(690f, 540f)
                lineTo(606f, 624f)
                lineTo(535f, 553f)
                lineTo(503f, 553f)
                quadTo(484f, 628f, 422.5f, 674f)
                quadTo(361f, 720f, 280f, 720f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null

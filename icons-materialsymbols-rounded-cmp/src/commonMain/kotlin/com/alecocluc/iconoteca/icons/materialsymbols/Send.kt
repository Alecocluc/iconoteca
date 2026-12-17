package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Send: ImageVector
    get() {
        if (_Send != null) {
            return _Send!!
        }
        _Send = ImageVector.Builder(
            name = "Send",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(814f, 508f)
                lineTo(162f, 782f)
                quadTo(147f, 788f, 133.5f, 779.5f)
                quadTo(120f, 771f, 120f, 755f)
                lineTo(120f, 205f)
                quadTo(120f, 189f, 133.5f, 180.5f)
                quadTo(147f, 172f, 162f, 178f)
                lineTo(814f, 452f)
                quadTo(832f, 460f, 832f, 480f)
                quadTo(832f, 500f, 814f, 508f)
                close()
                moveTo(180f, 707f)
                lineTo(724f, 480f)
                lineTo(180f, 250f)
                lineTo(180f, 418f)
                lineTo(422f, 480f)
                lineTo(180f, 540f)
                lineTo(180f, 707f)
                close()
                moveTo(180f, 707f)
                lineTo(180f, 250f)
                lineTo(180f, 707f)
                close()
            }
        }.build()
        return _Send!!
    }

@Suppress("ObjectPropertyName")
private var _Send: ImageVector? = null

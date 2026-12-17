package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LooksOne: ImageVector
    get() {
        if (_LooksOne != null) {
            return _LooksOne!!
        }
        _LooksOne = ImageVector.Builder(
            name = "LooksOne",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(492f, 337f)
                lineTo(492f, 653f)
                quadTo(492f, 665.75f, 500.68f, 674.37f)
                quadTo(509.35f, 683f, 522.18f, 683f)
                quadTo(535f, 683f, 543.5f, 674.37f)
                quadTo(552f, 665.75f, 552f, 653f)
                lineTo(552f, 307f)
                quadTo(552f, 294.25f, 543.38f, 285.62f)
                quadTo(534.75f, 277f, 522f, 277f)
                lineTo(439f, 277f)
                quadTo(426.25f, 277f, 417.63f, 285.68f)
                quadTo(409f, 294.35f, 409f, 307.18f)
                quadTo(409f, 320f, 417.63f, 328.5f)
                quadTo(426.25f, 337f, 439f, 337f)
                lineTo(492f, 337f)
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
        return _LooksOne!!
    }

@Suppress("ObjectPropertyName")
private var _LooksOne: ImageVector? = null

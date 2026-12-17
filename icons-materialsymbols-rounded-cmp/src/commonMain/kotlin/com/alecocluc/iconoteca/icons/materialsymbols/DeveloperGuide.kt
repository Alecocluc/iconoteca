package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DeveloperGuide: ImageVector
    get() {
        if (_DeveloperGuide != null) {
            return _DeveloperGuide!!
        }
        _DeveloperGuide = ImageVector.Builder(
            name = "DeveloperGuide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(676f, 180f)
                lineTo(676f, 432f)
                quadTo(676f, 441.39f, 668.5f, 445.7f)
                quadTo(661f, 450f, 653f, 445f)
                lineTo(593f, 409f)
                quadTo(585f, 404f, 578f, 404f)
                quadTo(571f, 404f, 563f, 409f)
                lineTo(503f, 445f)
                quadTo(495f, 450f, 487.5f, 445.7f)
                quadTo(480f, 441.39f, 480f, 432f)
                lineTo(480f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _DeveloperGuide!!
    }

@Suppress("ObjectPropertyName")
private var _DeveloperGuide: ImageVector? = null

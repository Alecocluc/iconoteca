package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FileMap: ImageVector
    get() {
        if (_FileMap != null) {
            return _FileMap!!
        }
        _FileMap = ImageVector.Builder(
            name = "FileMap",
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
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(480f, 239f)
                quadTo(403.21f, 239f, 344.6f, 292f)
                quadTo(286f, 345f, 286f, 436f)
                quadTo(286f, 512f, 347f, 584.5f)
                quadTo(408f, 657f, 460f, 703f)
                quadTo(464.5f, 707f, 469.75f, 709f)
                quadTo(475f, 711f, 480f, 711f)
                quadTo(485f, 711f, 490f, 709.5f)
                quadTo(495f, 708f, 500f, 704f)
                quadTo(553f, 658f, 613.5f, 585f)
                quadTo(674f, 512f, 674f, 436f)
                quadTo(674f, 345f, 615.4f, 292f)
                quadTo(556.79f, 239f, 480f, 239f)
                close()
                moveTo(440.5f, 475.5f)
                quadTo(424f, 459f, 424f, 436f)
                quadTo(424f, 413f, 440.5f, 396.5f)
                quadTo(457f, 380f, 480f, 380f)
                quadTo(503f, 380f, 519.5f, 396.5f)
                quadTo(536f, 413f, 536f, 436f)
                quadTo(536f, 459f, 519.5f, 475.5f)
                quadTo(503f, 492f, 480f, 492f)
                quadTo(457f, 492f, 440.5f, 475.5f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _FileMap!!
    }

@Suppress("ObjectPropertyName")
private var _FileMap: ImageVector? = null

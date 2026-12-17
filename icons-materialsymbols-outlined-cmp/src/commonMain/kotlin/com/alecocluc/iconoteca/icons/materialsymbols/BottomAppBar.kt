package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BottomAppBar: ImageVector
    get() {
        if (_BottomAppBar != null) {
            return _BottomAppBar!!
        }
        _BottomAppBar = ImageVector.Builder(
            name = "BottomAppBar",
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
                moveTo(180f, 637f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 637f)
                lineTo(548f, 637f)
                quadTo(534f, 651f, 516.84f, 659f)
                quadTo(499.67f, 667f, 479.84f, 667f)
                quadTo(460f, 667f, 443f, 659f)
                quadTo(426f, 651f, 412f, 637f)
                lineTo(180f, 637f)
                close()
                moveTo(501f, 598f)
                quadTo(510f, 589f, 510f, 577f)
                quadTo(510f, 565f, 501f, 556f)
                quadTo(492f, 547f, 480f, 547f)
                quadTo(468f, 547f, 459f, 556f)
                quadTo(450f, 565f, 450f, 577f)
                quadTo(450f, 589f, 459f, 598f)
                quadTo(468f, 607f, 480f, 607f)
                quadTo(492f, 607f, 501f, 598f)
                close()
                moveTo(180f, 577f)
                lineTo(390f, 577f)
                quadTo(390f, 541f, 417f, 514f)
                quadTo(444f, 487f, 480f, 487f)
                quadTo(516f, 487f, 543f, 514f)
                quadTo(570f, 541f, 570f, 577f)
                lineTo(780f, 577f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 577f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _BottomAppBar!!
    }

@Suppress("ObjectPropertyName")
private var _BottomAppBar: ImageVector? = null

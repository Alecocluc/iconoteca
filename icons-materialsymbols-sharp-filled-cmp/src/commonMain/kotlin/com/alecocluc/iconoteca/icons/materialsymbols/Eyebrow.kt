package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Eyebrow: ImageVector
    get() {
        if (_Eyebrow != null) {
            return _Eyebrow!!
        }
        _Eyebrow = ImageVector.Builder(
            name = "Eyebrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(609f, 553f)
                quadTo(567f, 553f, 519.5f, 561f)
                quadTo(472f, 569f, 409f, 588.5f)
                quadTo(346f, 608f, 262f, 640.5f)
                quadTo(178f, 673f, 62f, 722f)
                lineTo(20f, 695f)
                lineTo(20f, 363f)
                quadTo(167f, 332f, 312.5f, 306f)
                quadTo(458f, 280f, 609f, 280f)
                quadTo(743f, 280f, 831f, 378.5f)
                quadTo(919f, 477f, 940f, 650f)
                lineTo(885f, 669f)
                quadTo(815f, 615f, 741.5f, 584f)
                quadTo(668f, 553f, 609f, 553f)
                close()
                moveTo(609f, 493f)
                quadTo(674f, 493f, 734.5f, 514.5f)
                quadTo(795f, 536f, 870f, 585f)
                quadTo(847f, 476f, 774.5f, 408f)
                quadTo(702f, 340f, 608f, 340f)
                quadTo(472f, 340f, 341.5f, 361f)
                quadTo(211f, 382f, 80f, 413f)
                lineTo(80f, 647f)
                quadTo(193f, 602f, 274.5f, 572.5f)
                quadTo(356f, 543f, 416.5f, 525f)
                quadTo(477f, 507f, 522.5f, 500f)
                quadTo(568f, 493f, 609f, 493f)
                close()
                moveTo(609f, 493f)
                quadTo(568f, 493f, 522.5f, 500f)
                quadTo(477f, 507f, 416.5f, 525f)
                quadTo(356f, 543f, 274.5f, 572.5f)
                quadTo(193f, 602f, 80f, 647f)
                lineTo(80f, 413f)
                quadTo(211f, 382f, 341.5f, 361f)
                quadTo(472f, 340f, 608f, 340f)
                quadTo(702f, 340f, 774.5f, 408f)
                quadTo(847f, 476f, 870f, 585f)
                quadTo(795f, 536f, 734.5f, 514.5f)
                quadTo(674f, 493f, 609f, 493f)
                close()
            }
        }.build()
        return _Eyebrow!!
    }

@Suppress("ObjectPropertyName")
private var _Eyebrow: ImageVector? = null

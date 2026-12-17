package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Footprint: ImageVector
    get() {
        if (_Footprint != null) {
            return _Footprint!!
        }
        _Footprint = ImageVector.Builder(
            name = "Footprint",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 40f)
                quadTo(345f, 40f, 392.5f, 115.5f)
                quadTo(440f, 191f, 440f, 280f)
                quadTo(440f, 325f, 429.5f, 365f)
                quadTo(419f, 405f, 408f, 435f)
                lineTo(133f, 492f)
                quadTo(118f, 465f, 99f, 410.5f)
                quadTo(80f, 356f, 80f, 280f)
                quadTo(80f, 177f, 131f, 108.5f)
                quadTo(182f, 40f, 260f, 40f)
                close()
                moveTo(315f, 720f)
                quadTo(241f, 720f, 201.5f, 667.5f)
                quadTo(162f, 615f, 160f, 547f)
                lineTo(413f, 494f)
                quadTo(422f, 511f, 431f, 536f)
                quadTo(440f, 561f, 440f, 587f)
                quadTo(440f, 644f, 404.5f, 682f)
                quadTo(369f, 720f, 315f, 720f)
                close()
                moveTo(700f, 240f)
                quadTo(778f, 240f, 829f, 308.5f)
                quadTo(880f, 377f, 880f, 480f)
                quadTo(880f, 555f, 861.5f, 610f)
                quadTo(843f, 665f, 828f, 691f)
                lineTo(552f, 635f)
                quadTo(541f, 605f, 530.5f, 565f)
                quadTo(520f, 525f, 520f, 480f)
                quadTo(520f, 391f, 567.5f, 315.5f)
                quadTo(615f, 240f, 700f, 240f)
                close()
                moveTo(645f, 920f)
                quadTo(591f, 920f, 555.5f, 882f)
                quadTo(520f, 844f, 520f, 787f)
                quadTo(520f, 761f, 529f, 736f)
                quadTo(538f, 711f, 547f, 694f)
                lineTo(800f, 745f)
                quadTo(798f, 813f, 758.5f, 866.5f)
                quadTo(719f, 920f, 645f, 920f)
                close()
            }
        }.build()
        return _Footprint!!
    }

@Suppress("ObjectPropertyName")
private var _Footprint: ImageVector? = null

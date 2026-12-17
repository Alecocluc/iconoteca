package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Biotech: ImageVector
    get() {
        if (_Biotech != null) {
            return _Biotech!!
        }
        _Biotech = ImageVector.Builder(
            name = "Biotech",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 840f)
                lineTo(200f, 780f)
                lineTo(408f, 780f)
                lineTo(408f, 676f)
                lineTo(393f, 676f)
                quadTo(312f, 676f, 256f, 620f)
                quadTo(200f, 564f, 200f, 483f)
                quadTo(200f, 422f, 235f, 372f)
                quadTo(270f, 322f, 327f, 302f)
                quadTo(325f, 317f, 327.5f, 332f)
                quadTo(330f, 347f, 337f, 361f)
                quadTo(300f, 375f, 280f, 409f)
                quadTo(260f, 443f, 260f, 483f)
                quadTo(260f, 538f, 299f, 577f)
                quadTo(338f, 616f, 393f, 616f)
                lineTo(740f, 616f)
                lineTo(740f, 676f)
                lineTo(508f, 676f)
                lineTo(508f, 780f)
                lineTo(760f, 780f)
                lineTo(760f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(580f, 473f)
                lineTo(566f, 436f)
                lineTo(523f, 452f)
                lineTo(498f, 384f)
                quadTo(512f, 370f, 519f, 352.5f)
                quadTo(526f, 335f, 526f, 315f)
                quadTo(526f, 276f, 500f, 247.5f)
                quadTo(474f, 219f, 435f, 215f)
                lineTo(413f, 156f)
                lineTo(454f, 141f)
                lineTo(440f, 104f)
                lineTo(506f, 80f)
                lineTo(520f, 117f)
                lineTo(560f, 103f)
                lineTo(673f, 398f)
                lineTo(630f, 413f)
                lineTo(644f, 450f)
                lineTo(580f, 473f)
                close()
                moveTo(390.5f, 350.5f)
                quadTo(376f, 336f, 376f, 315f)
                quadTo(376f, 294f, 390.5f, 279.5f)
                quadTo(405f, 265f, 426f, 265f)
                quadTo(447f, 265f, 461.5f, 279.5f)
                quadTo(476f, 294f, 476f, 315f)
                quadTo(476f, 336f, 461.5f, 350.5f)
                quadTo(447f, 365f, 426f, 365f)
                quadTo(405f, 365f, 390.5f, 350.5f)
                close()
            }
        }.build()
        return _Biotech!!
    }

@Suppress("ObjectPropertyName")
private var _Biotech: ImageVector? = null

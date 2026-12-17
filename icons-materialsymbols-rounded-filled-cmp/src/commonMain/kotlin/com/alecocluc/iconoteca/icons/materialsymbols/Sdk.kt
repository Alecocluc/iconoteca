package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Sdk: ImageVector
    get() {
        if (_Sdk != null) {
            return _Sdk!!
        }
        _Sdk = ImageVector.Builder(
            name = "Sdk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 245f)
                quadTo(120f, 235f, 123.5f, 226.5f)
                quadTo(127f, 218f, 134f, 210f)
                lineTo(191f, 136f)
                quadTo(197f, 128f, 205.5f, 124f)
                quadTo(214f, 120f, 224f, 120f)
                lineTo(737f, 120f)
                quadTo(747f, 120f, 755.5f, 124f)
                quadTo(764f, 128f, 770f, 136f)
                lineTo(827f, 210f)
                quadTo(832f, 218f, 836f, 226.5f)
                quadTo(840f, 235f, 840f, 245f)
                lineTo(840f, 780f)
                quadTo(840f, 805f, 822.5f, 822.5f)
                quadTo(805f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(198f, 225f)
                lineTo(762f, 225f)
                lineTo(726f, 180f)
                lineTo(234f, 180f)
                lineTo(198f, 225f)
                close()
                moveTo(640f, 533f)
                lineTo(570f, 603f)
                quadTo(562f, 611f, 562f, 623f)
                quadTo(562f, 635f, 570f, 643f)
                quadTo(578f, 651f, 590f, 651f)
                quadTo(602f, 651f, 610f, 643f)
                lineTo(699f, 554f)
                quadTo(708f, 545f, 708f, 533f)
                quadTo(708f, 521f, 699f, 512f)
                lineTo(610f, 423f)
                quadTo(602f, 415f, 590f, 415f)
                quadTo(578f, 415f, 570f, 423f)
                quadTo(562f, 431f, 562f, 443f)
                quadTo(562f, 455f, 570f, 463f)
                lineTo(640f, 533f)
                close()
                moveTo(320f, 537f)
                lineTo(390f, 467f)
                quadTo(398f, 459f, 398f, 447f)
                quadTo(398f, 435f, 390f, 427f)
                quadTo(382f, 419f, 370f, 419f)
                quadTo(358f, 419f, 350f, 427f)
                lineTo(261f, 516f)
                quadTo(252f, 525f, 252f, 537f)
                quadTo(252f, 549f, 261f, 558f)
                lineTo(350f, 647f)
                quadTo(358f, 655f, 370f, 655f)
                quadTo(382f, 655f, 390f, 647f)
                quadTo(398f, 639f, 398f, 627f)
                quadTo(398f, 615f, 390f, 607f)
                lineTo(320f, 537f)
                close()
            }
        }.build()
        return _Sdk!!
    }

@Suppress("ObjectPropertyName")
private var _Sdk: ImageVector? = null

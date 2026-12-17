package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EditLocation: ImageVector
    get() {
        if (_EditLocation != null) {
            return _EditLocation!!
        }
        _EditLocation = ImageVector.Builder(
            name = "EditLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(540f, 383f)
                lineTo(497f, 340f)
                lineTo(359f, 477f)
                quadTo(354f, 482f, 352f, 487f)
                quadTo(350f, 492f, 350f, 498f)
                lineTo(350f, 515f)
                quadTo(350f, 521f, 354.5f, 525.5f)
                quadTo(359f, 530f, 365f, 530f)
                lineTo(382f, 530f)
                quadTo(388f, 530f, 393f, 528f)
                quadTo(398f, 526f, 403f, 521f)
                lineTo(540f, 383f)
                close()
                moveTo(573f, 350f)
                lineTo(600f, 323f)
                quadTo(603f, 320f, 603f, 315.5f)
                quadTo(603f, 311f, 600f, 308f)
                lineTo(572f, 280f)
                quadTo(569f, 277f, 564.5f, 277f)
                quadTo(560f, 277f, 557f, 280f)
                lineTo(530f, 307f)
                lineTo(573f, 350f)
                close()
                moveTo(480f, 801f)
                quadTo(613f, 680f, 676.5f, 581.5f)
                quadTo(740f, 483f, 740f, 408f)
                quadTo(740f, 290f, 664.5f, 215f)
                quadTo(589f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215f)
                quadTo(220f, 290f, 220f, 408f)
                quadTo(220f, 483f, 285f, 581.5f)
                quadTo(350f, 680f, 480f, 801f)
                close()
                moveTo(458.5f, 856.5f)
                quadTo(448f, 853f, 440f, 845f)
                quadTo(398f, 807f, 349f, 757.5f)
                quadTo(300f, 708f, 258f, 651f)
                quadTo(216f, 594f, 188f, 532f)
                quadTo(160f, 470f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 470f, 772f, 532f)
                quadTo(744f, 594f, 702f, 651f)
                quadTo(660f, 708f, 611f, 757.5f)
                quadTo(562f, 807f, 520f, 845f)
                quadTo(512f, 853f, 501.5f, 856.5f)
                quadTo(491f, 860f, 480f, 860f)
                quadTo(469f, 860f, 458.5f, 856.5f)
                close()
                moveTo(480f, 400f)
                close()
            }
        }.build()
        return _EditLocation!!
    }

@Suppress("ObjectPropertyName")
private var _EditLocation: ImageVector? = null

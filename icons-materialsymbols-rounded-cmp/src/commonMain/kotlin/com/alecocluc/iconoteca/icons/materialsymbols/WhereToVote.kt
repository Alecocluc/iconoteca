package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WhereToVote: ImageVector
    get() {
        if (_WhereToVote != null) {
            return _WhereToVote!!
        }
        _WhereToVote = ImageVector.Builder(
            name = "WhereToVote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 433f)
                lineTo(394f, 389f)
                quadTo(385f, 380f, 372.5f, 380.5f)
                quadTo(360f, 381f, 351f, 390f)
                quadTo(342f, 399f, 342f, 411.5f)
                quadTo(342f, 424f, 351f, 433f)
                lineTo(417f, 498f)
                quadTo(426f, 507f, 438f, 507f)
                quadTo(450f, 507f, 459f, 498f)
                lineTo(609f, 348f)
                quadTo(618f, 339f, 618f, 326.5f)
                quadTo(618f, 314f, 609f, 305f)
                quadTo(600f, 296f, 587.5f, 296f)
                quadTo(575f, 296f, 566f, 305f)
                lineTo(438f, 433f)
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
        return _WhereToVote!!
    }

@Suppress("ObjectPropertyName")
private var _WhereToVote: ImageVector? = null

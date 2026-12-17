package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddLocation: ImageVector
    get() {
        if (_AddLocation != null) {
            return _AddLocation!!
        }
        _AddLocation = ImageVector.Builder(
            name = "AddLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 430f)
                lineTo(450f, 520f)
                quadTo(450f, 532.75f, 458.68f, 541.37f)
                quadTo(467.35f, 550f, 480.18f, 550f)
                quadTo(493f, 550f, 501.5f, 541.37f)
                quadTo(510f, 532.75f, 510f, 520f)
                lineTo(510f, 430f)
                lineTo(600f, 430f)
                quadTo(612.75f, 430f, 621.38f, 421.32f)
                quadTo(630f, 412.65f, 630f, 399.82f)
                quadTo(630f, 387f, 621.38f, 378.5f)
                quadTo(612.75f, 370f, 600f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 280f)
                quadTo(510f, 267.25f, 501.32f, 258.62f)
                quadTo(492.65f, 250f, 479.82f, 250f)
                quadTo(467f, 250f, 458.5f, 258.62f)
                quadTo(450f, 267.25f, 450f, 280f)
                lineTo(450f, 370f)
                lineTo(360f, 370f)
                quadTo(347.25f, 370f, 338.63f, 378.68f)
                quadTo(330f, 387.35f, 330f, 400.18f)
                quadTo(330f, 413f, 338.63f, 421.5f)
                quadTo(347.25f, 430f, 360f, 430f)
                lineTo(450f, 430f)
                close()
                moveTo(480f, 801f)
                quadTo(613f, 680f, 676.5f, 581.5f)
                quadTo(740f, 483f, 740f, 408f)
                quadTo(740f, 290.21f, 664.5f, 215.1f)
                quadTo(589f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215.1f)
                quadTo(220f, 290.21f, 220f, 408f)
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
                quadTo(512f, 853f, 501.25f, 856.5f)
                quadTo(490.5f, 860f, 479.75f, 860f)
                quadTo(469f, 860f, 458.5f, 856.5f)
                close()
                moveTo(480f, 400f)
                close()
            }
        }.build()
        return _AddLocation!!
    }

@Suppress("ObjectPropertyName")
private var _AddLocation: ImageVector? = null

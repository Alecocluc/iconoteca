package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PersonPinCircle: ImageVector
    get() {
        if (_PersonPinCircle != null) {
            return _PersonPinCircle!!
        }
        _PersonPinCircle = ImageVector.Builder(
            name = "PersonPinCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(555.5f, 574.5f)
                quadTo(592f, 559f, 618f, 530f)
                quadTo(622f, 525f, 624f, 520f)
                quadTo(626f, 515f, 626f, 510f)
                quadTo(626f, 502f, 622f, 495f)
                quadTo(618f, 488f, 610f, 483f)
                quadTo(580f, 466f, 547f, 458f)
                quadTo(514f, 450f, 480f, 450f)
                quadTo(446f, 450f, 413f, 458f)
                quadTo(380f, 466f, 350f, 483f)
                quadTo(343f, 488f, 339f, 495f)
                quadTo(335f, 502f, 335f, 510f)
                quadTo(335f, 515f, 336.5f, 520f)
                quadTo(338f, 525f, 342f, 530f)
                quadTo(368f, 559f, 404.5f, 574.5f)
                quadTo(441f, 590f, 480f, 590f)
                quadTo(519f, 590f, 555.5f, 574.5f)
                close()
                moveTo(480f, 390f)
                quadTo(509f, 390f, 529.5f, 369.5f)
                quadTo(550f, 349f, 550f, 320f)
                quadTo(550f, 291f, 529.5f, 270.5f)
                quadTo(509f, 250f, 480f, 250f)
                quadTo(451f, 250f, 430.5f, 270.5f)
                quadTo(410f, 291f, 410f, 320f)
                quadTo(410f, 349f, 430.5f, 369.5f)
                quadTo(451f, 390f, 480f, 390f)
                close()
            }
        }.build()
        return _PersonPinCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPinCircle: ImageVector? = null

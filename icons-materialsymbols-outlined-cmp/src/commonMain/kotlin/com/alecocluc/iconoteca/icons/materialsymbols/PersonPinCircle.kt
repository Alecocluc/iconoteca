package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PersonPinCircle: ImageVector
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
                moveTo(572.5f, 566f)
                quadTo(614f, 542f, 639f, 502f)
                quadTo(605f, 476f, 564.78f, 463f)
                quadTo(524.57f, 450f, 479.78f, 450f)
                quadTo(435f, 450f, 395f, 463f)
                quadTo(355f, 476f, 321f, 502f)
                quadTo(346f, 542f, 387.5f, 566f)
                quadTo(429f, 590f, 480f, 590f)
                quadTo(531f, 590f, 572.5f, 566f)
                close()
                moveTo(480.09f, 390f)
                quadTo(509f, 390f, 529.5f, 369.41f)
                quadTo(550f, 348.82f, 550f, 319.91f)
                quadTo(550f, 291f, 529.41f, 270.5f)
                quadTo(508.82f, 250f, 479.91f, 250f)
                quadTo(451f, 250f, 430.5f, 270.59f)
                quadTo(410f, 291.18f, 410f, 320.09f)
                quadTo(410f, 349f, 430.59f, 369.5f)
                quadTo(451.18f, 390f, 480.09f, 390f)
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
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
                moveTo(480f, 400f)
                close()
            }
        }.build()
        return _PersonPinCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPinCircle: ImageVector? = null

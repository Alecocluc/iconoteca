package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FlagCircle: ImageVector
    get() {
        if (_FlagCircle != null) {
            return _FlagCircle!!
        }
        _FlagCircle = ImageVector.Builder(
            name = "FlagCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(375f, 520f)
                lineTo(480f, 520f)
                lineTo(512f, 583f)
                quadTo(516f, 591f, 523.5f, 595.5f)
                quadTo(531f, 600f, 539f, 600f)
                lineTo(690f, 600f)
                quadTo(703f, 600f, 711.5f, 591.5f)
                quadTo(720f, 583f, 720f, 570f)
                lineTo(720f, 390f)
                quadTo(720f, 377f, 711.5f, 368.5f)
                quadTo(703f, 360f, 690f, 360f)
                lineTo(600f, 360f)
                lineTo(568f, 297f)
                quadTo(564f, 289f, 556.5f, 284.5f)
                quadTo(549f, 280f, 541f, 280f)
                lineTo(350f, 280f)
                quadTo(337f, 280f, 328.5f, 288.5f)
                quadTo(320f, 297f, 320f, 310f)
                lineTo(320f, 693f)
                quadTo(320f, 704f, 328.5f, 712f)
                quadTo(337f, 720f, 348f, 720f)
                quadTo(359f, 720f, 367f, 711.5f)
                quadTo(375f, 703f, 375f, 692f)
                lineTo(375f, 520f)
                close()
                moveTo(557f, 545f)
                lineTo(517f, 465f)
                lineTo(375f, 465f)
                lineTo(375f, 335f)
                lineTo(523f, 335f)
                lineTo(563f, 415f)
                lineTo(665f, 415f)
                lineTo(665f, 545f)
                lineTo(557f, 545f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _FlagCircle!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCircle: ImageVector? = null

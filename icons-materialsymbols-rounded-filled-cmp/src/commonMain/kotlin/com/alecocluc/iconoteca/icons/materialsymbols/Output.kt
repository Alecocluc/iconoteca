package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Output: ImageVector
    get() {
        if (_Output != null) {
            return _Output!!
        }
        _Output = ImageVector.Builder(
            name = "Output",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 240f)
                quadTo(840f, 252.75f, 831.32f, 261.37f)
                quadTo(822.65f, 270f, 809.82f, 270f)
                quadTo(797f, 270f, 788.5f, 261.37f)
                quadTo(780f, 252.75f, 780f, 240f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 720f)
                quadTo(780f, 707.25f, 788.68f, 698.62f)
                quadTo(797.35f, 690f, 810.18f, 690f)
                quadTo(823f, 690f, 831.5f, 698.62f)
                quadTo(840f, 707.25f, 840f, 720f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(765f, 510f)
                lineTo(390f, 510f)
                quadTo(377.25f, 510f, 368.63f, 501.32f)
                quadTo(360f, 492.65f, 360f, 479.82f)
                quadTo(360f, 467f, 368.63f, 458.5f)
                quadTo(377.25f, 450f, 390f, 450f)
                lineTo(765f, 450f)
                lineTo(673f, 357f)
                quadTo(665f, 348f, 664.5f, 335.9f)
                quadTo(664f, 323.8f, 673f, 315f)
                quadTo(682f, 306f, 694f, 306f)
                quadTo(706f, 306f, 715f, 315f)
                lineTo(859f, 459f)
                quadTo(864f, 464f, 866f, 469.13f)
                quadTo(868f, 474.27f, 868f, 480.13f)
                quadTo(868f, 486f, 866f, 491f)
                quadTo(864f, 496f, 859f, 501f)
                lineTo(715f, 645f)
                quadTo(706f, 654f, 694f, 654f)
                quadTo(682f, 654f, 673f, 645f)
                quadTo(664f, 636f, 664f, 624f)
                quadTo(664f, 612f, 673f, 603f)
                lineTo(765f, 510f)
                close()
            }
        }.build()
        return _Output!!
    }

@Suppress("ObjectPropertyName")
private var _Output: ImageVector? = null

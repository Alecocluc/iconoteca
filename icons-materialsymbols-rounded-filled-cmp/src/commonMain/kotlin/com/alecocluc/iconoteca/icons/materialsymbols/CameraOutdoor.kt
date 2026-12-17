package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CameraOutdoor: ImageVector
    get() {
        if (_CameraOutdoor != null) {
            return _CameraOutdoor!!
        }
        _CameraOutdoor = ImageVector.Builder(
            name = "CameraOutdoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 840f)
                quadTo(195f, 840f, 177.5f, 822.5f)
                quadTo(160f, 805f, 160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 376f, 166.5f, 363f)
                quadTo(173f, 350f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(460f, 135f, 480f, 135f)
                quadTo(500f, 135f, 516f, 147f)
                lineTo(776f, 342f)
                quadTo(787f, 350f, 793.5f, 363f)
                quadTo(800f, 376f, 800f, 390f)
                lineTo(800f, 450f)
                quadTo(800f, 463f, 791.5f, 471.5f)
                quadTo(783f, 480f, 770f, 480f)
                lineTo(510f, 480f)
                quadTo(483f, 480f, 464f, 499f)
                quadTo(445f, 518f, 445f, 545f)
                lineTo(445f, 715f)
                quadTo(445f, 742f, 464f, 761f)
                quadTo(483f, 780f, 510f, 780f)
                lineTo(770f, 780f)
                quadTo(783f, 780f, 791.5f, 788.5f)
                quadTo(800f, 797f, 800f, 810f)
                quadTo(800f, 823f, 791.5f, 831.5f)
                quadTo(783f, 840f, 770f, 840f)
                lineTo(220f, 840f)
                close()
                moveTo(510f, 750f)
                quadTo(496f, 750f, 485.5f, 739.5f)
                quadTo(475f, 729f, 475f, 715f)
                lineTo(475f, 545f)
                quadTo(475f, 531f, 485.5f, 520.5f)
                quadTo(496f, 510f, 510f, 510f)
                lineTo(685f, 510f)
                quadTo(699f, 510f, 709.5f, 520.5f)
                quadTo(720f, 531f, 720f, 545f)
                lineTo(720f, 600f)
                lineTo(778f, 567f)
                quadTo(786f, 562f, 793f, 566.5f)
                quadTo(800f, 571f, 800f, 580f)
                lineTo(800f, 680f)
                quadTo(800f, 689f, 793f, 693.5f)
                quadTo(786f, 698f, 778f, 693f)
                lineTo(720f, 660f)
                lineTo(720f, 715f)
                quadTo(720f, 729f, 709.5f, 739.5f)
                quadTo(699f, 750f, 685f, 750f)
                lineTo(510f, 750f)
                close()
            }
        }.build()
        return _CameraOutdoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOutdoor: ImageVector? = null

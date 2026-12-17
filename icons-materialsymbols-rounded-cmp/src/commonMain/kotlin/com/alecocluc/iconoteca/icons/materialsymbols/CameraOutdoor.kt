package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CameraOutdoor: ImageVector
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
                quadTo(785.59f, 562f, 792.79f, 566.5f)
                quadTo(800f, 571f, 800f, 580f)
                lineTo(800f, 680f)
                quadTo(800f, 688.61f, 793f, 693.3f)
                quadTo(786f, 698f, 778f, 693f)
                lineTo(720f, 660f)
                lineTo(720f, 715f)
                quadTo(720f, 729f, 709.5f, 739.5f)
                quadTo(699f, 750f, 685f, 750f)
                lineTo(510f, 750f)
                close()
                moveTo(160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(459.68f, 135f, 479.84f, 135f)
                quadTo(500f, 135f, 516f, 147f)
                lineTo(788f, 351f)
                quadTo(800.24f, 360f, 800.62f, 372f)
                quadTo(801f, 384f, 794.2f, 393f)
                quadTo(787.41f, 402f, 775.7f, 405f)
                quadTo(764f, 408f, 752f, 399f)
                lineTo(480f, 195f)
                lineTo(220f, 390f)
                lineTo(220f, 780f)
                lineTo(770f, 780f)
                quadTo(782.75f, 780f, 791.38f, 788.68f)
                quadTo(800f, 797.35f, 800f, 810.18f)
                quadTo(800f, 823f, 791.38f, 831.5f)
                quadTo(782.75f, 840f, 770f, 840f)
                lineTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _CameraOutdoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOutdoor: ImageVector? = null

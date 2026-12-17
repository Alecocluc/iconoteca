package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddPhotoAlternate: ImageVector
    get() {
        if (_AddPhotoAlternate != null) {
            return _AddPhotoAlternate!!
        }
        _AddPhotoAlternate = ImageVector.Builder(
            name = "AddPhotoAlternate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(515f, 120f)
                quadTo(527.75f, 120f, 536.38f, 128.68f)
                quadTo(545f, 137.35f, 545f, 150.18f)
                quadTo(545f, 163f, 536.38f, 171.5f)
                quadTo(527.75f, 180f, 515f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 445f)
                quadTo(780f, 432.25f, 788.68f, 423.62f)
                quadTo(797.35f, 415f, 810.18f, 415f)
                quadTo(823f, 415f, 831.5f, 423.62f)
                quadTo(840f, 432.25f, 840f, 445f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(240f, 678f)
                lineTo(720f, 678f)
                lineTo(576f, 486f)
                lineTo(449f, 653f)
                lineTo(355f, 529f)
                lineTo(240f, 678f)
                close()
                moveTo(693f, 268f)
                lineTo(635f, 268f)
                quadTo(622.25f, 268f, 613.63f, 259.32f)
                quadTo(605f, 250.65f, 605f, 237.82f)
                quadTo(605f, 225f, 613.63f, 216.5f)
                quadTo(622.25f, 208f, 635f, 208f)
                lineTo(693f, 208f)
                lineTo(693f, 150f)
                quadTo(693f, 137.25f, 701.68f, 128.62f)
                quadTo(710.35f, 120f, 723.18f, 120f)
                quadTo(736f, 120f, 744.5f, 128.62f)
                quadTo(753f, 137.25f, 753f, 150f)
                lineTo(753f, 208f)
                lineTo(810f, 208f)
                quadTo(822.75f, 208f, 831.38f, 216.68f)
                quadTo(840f, 225.35f, 840f, 238.18f)
                quadTo(840f, 251f, 831.38f, 259.5f)
                quadTo(822.75f, 268f, 810f, 268f)
                lineTo(753f, 268f)
                lineTo(753f, 325f)
                quadTo(753f, 337.75f, 744.32f, 346.37f)
                quadTo(735.65f, 355f, 722.82f, 355f)
                quadTo(710f, 355f, 701.5f, 346.37f)
                quadTo(693f, 337.75f, 693f, 325f)
                lineTo(693f, 268f)
                close()
            }
        }.build()
        return _AddPhotoAlternate!!
    }

@Suppress("ObjectPropertyName")
private var _AddPhotoAlternate: ImageVector? = null

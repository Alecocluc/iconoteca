package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NotificationSettings: ImageVector
    get() {
        if (_NotificationSettings != null) {
            return _NotificationSettings!!
        }
        _NotificationSettings = ImageVector.Builder(
            name = "NotificationSettings",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 302f, 300.5f, 231f)
                quadTo(361f, 160f, 459f, 157f)
                quadTo(445f, 185f, 437.5f, 215f)
                quadTo(430f, 245f, 430f, 277f)
                quadTo(430f, 336f, 453.5f, 386f)
                quadTo(477f, 436f, 517f, 471f)
                quadTo(557f, 506f, 609.5f, 524f)
                quadTo(662f, 542f, 720f, 535f)
                lineTo(720f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(660f, 474f)
                lineTo(655f, 426f)
                quadTo(634f, 420f, 615f, 409f)
                quadTo(596f, 398f, 580f, 383f)
                lineTo(538f, 403f)
                lineTo(503f, 349f)
                lineTo(541f, 319f)
                quadTo(535f, 299f, 535f, 277.5f)
                quadTo(535f, 256f, 541f, 236f)
                lineTo(503f, 206f)
                lineTo(538f, 151f)
                lineTo(580f, 171f)
                quadTo(597f, 157f, 615.5f, 146f)
                quadTo(634f, 135f, 655f, 129f)
                lineTo(660f, 80f)
                lineTo(720f, 80f)
                lineTo(726f, 129f)
                quadTo(747f, 135f, 765.5f, 146f)
                quadTo(784f, 157f, 801f, 171f)
                lineTo(843f, 151f)
                lineTo(878f, 206f)
                lineTo(840f, 236f)
                quadTo(846f, 256f, 846f, 277.5f)
                quadTo(846f, 299f, 840f, 319f)
                lineTo(878f, 349f)
                lineTo(843f, 403f)
                lineTo(801f, 383f)
                quadTo(785f, 398f, 766f, 409f)
                quadTo(747f, 420f, 726f, 426f)
                lineTo(720f, 474f)
                lineTo(660f, 474f)
                close()
                moveTo(762f, 349f)
                quadTo(792f, 319f, 792f, 277f)
                quadTo(792f, 235f, 762f, 205f)
                quadTo(732f, 175f, 690f, 175f)
                quadTo(648f, 175f, 618f, 205f)
                quadTo(588f, 235f, 588f, 277f)
                quadTo(588f, 319f, 618f, 349f)
                quadTo(648f, 379f, 690f, 379f)
                quadTo(732f, 379f, 762f, 349f)
                close()
            }
        }.build()
        return _NotificationSettings!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationSettings: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.History: ImageVector
    get() {
        if (_History != null) {
            return _History!!
        }
        _History = ImageVector.Builder(
            name = "History",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(477f, 840f)
                quadTo(335f, 840f, 233.5f, 744.5f)
                quadTo(132f, 649f, 121f, 509f)
                quadTo(120f, 497f, 128.5f, 488f)
                quadTo(137f, 479f, 150f, 479f)
                quadTo(162f, 479f, 170.5f, 487.5f)
                quadTo(179f, 496f, 181f, 509f)
                quadTo(192f, 624f, 276f, 702f)
                quadTo(360f, 780f, 477f, 780f)
                quadTo(604f, 780f, 692f, 691f)
                quadTo(780f, 602f, 780f, 475f)
                quadTo(780f, 351f, 691f, 265.5f)
                quadTo(602f, 180f, 477f, 180f)
                quadTo(409f, 180f, 349.5f, 211f)
                quadTo(290f, 242f, 246f, 293f)
                lineTo(321f, 293f)
                quadTo(334f, 293f, 342.5f, 301.5f)
                quadTo(351f, 310f, 351f, 323f)
                quadTo(351f, 336f, 342.5f, 344.5f)
                quadTo(334f, 353f, 321f, 353f)
                lineTo(172f, 353f)
                quadTo(159f, 353f, 150.5f, 344.5f)
                quadTo(142f, 336f, 142f, 323f)
                lineTo(142f, 175f)
                quadTo(142f, 162f, 150.5f, 153.5f)
                quadTo(159f, 145f, 172f, 145f)
                quadTo(185f, 145f, 193.5f, 153.5f)
                quadTo(202f, 162f, 202f, 175f)
                lineTo(202f, 251f)
                quadTo(254f, 190f, 325.5f, 155f)
                quadTo(397f, 120f, 477f, 120f)
                quadTo(552f, 120f, 618f, 148f)
                quadTo(684f, 176f, 733.5f, 224.5f)
                quadTo(783f, 273f, 811.5f, 338f)
                quadTo(840f, 403f, 840f, 478f)
                quadTo(840f, 553f, 811.5f, 619f)
                quadTo(783f, 685f, 733.5f, 734f)
                quadTo(684f, 783f, 618f, 811.5f)
                quadTo(552f, 840f, 477f, 840f)
                close()
                moveTo(511f, 466f)
                lineTo(626f, 579f)
                quadTo(635f, 588f, 635f, 600.5f)
                quadTo(635f, 613f, 626f, 622f)
                quadTo(617f, 631f, 605f, 631f)
                quadTo(593f, 631f, 584f, 622f)
                lineTo(460f, 500f)
                quadTo(455f, 495f, 453f, 489.5f)
                quadTo(451f, 484f, 451f, 478f)
                lineTo(451f, 307f)
                quadTo(451f, 294f, 459.5f, 285.5f)
                quadTo(468f, 277f, 481f, 277f)
                quadTo(494f, 277f, 502.5f, 285.5f)
                quadTo(511f, 294f, 511f, 307f)
                lineTo(511f, 466f)
                close()
            }
        }.build()
        return _History!!
    }

@Suppress("ObjectPropertyName")
private var _History: ImageVector? = null

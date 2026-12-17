package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameBumperLeft: ImageVector
    get() {
        if (_GameBumperLeft != null) {
            return _GameBumperLeft!!
        }
        _GameBumperLeft = ImageVector.Builder(
            name = "GameBumperLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 160f)
                lineTo(880f, 646f)
                quadTo(880f, 711f, 835f, 755.5f)
                quadTo(790f, 800f, 727f, 800f)
                lineTo(233f, 800f)
                quadTo(169f, 800f, 124.5f, 755.5f)
                quadTo(80f, 711f, 80f, 646f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 646f)
                quadTo(140f, 685f, 167f, 712.5f)
                quadTo(194f, 740f, 233f, 740f)
                lineTo(727f, 740f)
                quadTo(765f, 740f, 792.5f, 712.5f)
                quadTo(820f, 685f, 820f, 646f)
                lineTo(820f, 220f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(820f, 220f)
                close()
                moveTo(512f, 621f)
                lineTo(623f, 621f)
                quadTo(668f, 621f, 693.5f, 599.5f)
                quadTo(719f, 578f, 719f, 540f)
                quadTo(719f, 512f, 703.5f, 495.5f)
                quadTo(688f, 479f, 656f, 474f)
                lineTo(656f, 471f)
                quadTo(682f, 466f, 695f, 450.5f)
                quadTo(708f, 435f, 708f, 409f)
                quadTo(708f, 373f, 681.5f, 356.5f)
                quadTo(655f, 340f, 595f, 340f)
                lineTo(512f, 340f)
                lineTo(512f, 621f)
                close()
                moveTo(562f, 454f)
                lineTo(562f, 384f)
                lineTo(599f, 384f)
                quadTo(629f, 384f, 642.5f, 392.5f)
                quadTo(656f, 401f, 656f, 421f)
                quadTo(656f, 439f, 645f, 446.5f)
                quadTo(634f, 454f, 605f, 454f)
                lineTo(562f, 454f)
                close()
                moveTo(562f, 577f)
                lineTo(562f, 497f)
                lineTo(608f, 497f)
                quadTo(636f, 497f, 650.5f, 507.5f)
                quadTo(665f, 518f, 665f, 538f)
                quadTo(665f, 558f, 651.5f, 567.5f)
                quadTo(638f, 577f, 610f, 577f)
                lineTo(562f, 577f)
                close()
                moveTo(298f, 621f)
                lineTo(471f, 621f)
                lineTo(471f, 575f)
                lineTo(348f, 575f)
                lineTo(348f, 340f)
                lineTo(298f, 340f)
                lineTo(298f, 621f)
                close()
            }
        }.build()
        return _GameBumperLeft!!
    }

@Suppress("ObjectPropertyName")
private var _GameBumperLeft: ImageVector? = null

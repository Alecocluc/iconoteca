package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AssistantDevice: ImageVector
    get() {
        if (_AssistantDevice != null) {
            return _AssistantDevice!!
        }
        _AssistantDevice = ImageVector.Builder(
            name = "AssistantDevice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373.5f, 338.5f)
                quadTo(330f, 382f, 330f, 445f)
                quadTo(330f, 508f, 373.5f, 551.5f)
                quadTo(417f, 595f, 480f, 595f)
                quadTo(543f, 595f, 586.5f, 551.5f)
                quadTo(630f, 508f, 630f, 445f)
                quadTo(630f, 382f, 586.5f, 338.5f)
                quadTo(543f, 295f, 480f, 295f)
                quadTo(417f, 295f, 373.5f, 338.5f)
                close()
                moveTo(480f, 535f)
                quadTo(441f, 535f, 415.5f, 509.5f)
                quadTo(390f, 484f, 390f, 445f)
                quadTo(390f, 406f, 415.5f, 380.5f)
                quadTo(441f, 355f, 480f, 355f)
                quadTo(519f, 355f, 544.5f, 380.5f)
                quadTo(570f, 406f, 570f, 445f)
                quadTo(570f, 484f, 544.5f, 509.5f)
                quadTo(519f, 535f, 480f, 535f)
                close()
                moveTo(678f, 693f)
                quadTo(690f, 681f, 690f, 665f)
                quadTo(690f, 649f, 678f, 637f)
                quadTo(666f, 625f, 650f, 625f)
                quadTo(634f, 625f, 622f, 637f)
                quadTo(610f, 649f, 610f, 665f)
                quadTo(610f, 681f, 622f, 693f)
                quadTo(634f, 705f, 650f, 705f)
                quadTo(666f, 705f, 678f, 693f)
                close()
                moveTo(160f, 820f)
                lineTo(160f, 270f)
                quadTo(160f, 191f, 215.5f, 135.5f)
                quadTo(271f, 80f, 350f, 80f)
                lineTo(610f, 80f)
                quadTo(689f, 80f, 744.5f, 135.5f)
                quadTo(800f, 191f, 800f, 270f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                close()
                moveTo(220f, 755f)
                lineTo(740f, 755f)
                lineTo(740f, 270f)
                quadTo(740f, 215f, 702.5f, 177.5f)
                quadTo(665f, 140f, 610f, 140f)
                lineTo(350f, 140f)
                quadTo(295f, 140f, 257.5f, 177.5f)
                quadTo(220f, 215f, 220f, 270f)
                lineTo(220f, 755f)
                close()
                moveTo(253f, 755f)
                lineTo(740f, 755f)
                lineTo(220f, 755f)
                lineTo(253f, 755f)
                close()
                moveTo(220f, 755f)
                lineTo(740f, 755f)
                lineTo(220f, 755f)
                close()
            }
        }.build()
        return _AssistantDevice!!
    }

@Suppress("ObjectPropertyName")
private var _AssistantDevice: ImageVector? = null

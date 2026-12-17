package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Database: ImageVector
    get() {
        if (_Database != null) {
            return _Database!!
        }
        _Database = ImageVector.Builder(
            name = "Database",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740.5f, 391f)
                quadTo(840f, 342f, 840f, 280f)
                quadTo(840f, 217f, 740.5f, 168.5f)
                quadTo(641f, 120f, 480f, 120f)
                quadTo(319f, 120f, 219.5f, 168.5f)
                quadTo(120f, 217f, 120f, 280f)
                quadTo(120f, 342f, 219.5f, 391f)
                quadTo(319f, 440f, 480f, 440f)
                quadTo(641f, 440f, 740.5f, 391f)
                close()
                moveTo(592f, 531.5f)
                quadTo(654f, 523f, 709.5f, 505f)
                quadTo(765f, 487f, 802.5f, 458.5f)
                quadTo(840f, 430f, 840f, 390f)
                lineTo(840f, 490f)
                quadTo(840f, 530f, 802.5f, 558.5f)
                quadTo(765f, 587f, 709.5f, 605f)
                quadTo(654f, 623f, 592f, 631.5f)
                quadTo(530f, 640f, 480.5f, 640f)
                quadTo(431f, 640f, 368.5f, 631.5f)
                quadTo(306f, 623f, 250.5f, 604.5f)
                quadTo(195f, 586f, 157.5f, 557.5f)
                quadTo(120f, 529f, 120f, 490f)
                lineTo(120f, 390f)
                quadTo(120f, 429f, 157.5f, 457.5f)
                quadTo(195f, 486f, 250.5f, 504.5f)
                quadTo(306f, 523f, 368.5f, 531.5f)
                quadTo(431f, 540f, 480.5f, 540f)
                quadTo(530f, 540f, 592f, 531.5f)
                close()
                moveTo(592f, 731.5f)
                quadTo(654f, 723f, 709.5f, 705f)
                quadTo(765f, 687f, 802.5f, 658.5f)
                quadTo(840f, 630f, 840f, 590f)
                lineTo(840f, 690f)
                quadTo(840f, 730f, 802.5f, 758.5f)
                quadTo(765f, 787f, 709.5f, 805f)
                quadTo(654f, 823f, 592f, 831.5f)
                quadTo(530f, 840f, 480.5f, 840f)
                quadTo(431f, 840f, 368.5f, 831.5f)
                quadTo(306f, 823f, 250.5f, 804.5f)
                quadTo(195f, 786f, 157.5f, 757.5f)
                quadTo(120f, 729f, 120f, 690f)
                lineTo(120f, 590f)
                quadTo(120f, 629f, 157.5f, 657.5f)
                quadTo(195f, 686f, 250.5f, 704.5f)
                quadTo(306f, 723f, 368.5f, 731.5f)
                quadTo(431f, 740f, 480.5f, 740f)
                quadTo(530f, 740f, 592f, 731.5f)
                close()
            }
        }.build()
        return _Database!!
    }

@Suppress("ObjectPropertyName")
private var _Database: ImageVector? = null

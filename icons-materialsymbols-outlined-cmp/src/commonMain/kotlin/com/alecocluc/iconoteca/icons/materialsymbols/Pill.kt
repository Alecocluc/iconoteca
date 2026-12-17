package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Pill: ImageVector
    get() {
        if (_Pill != null) {
            return _Pill!!
        }
        _Pill = ImageVector.Builder(
            name = "Pill",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(345f, 840f)
                quadTo(251f, 840f, 185.5f, 774.5f)
                quadTo(120f, 709f, 120f, 615f)
                quadTo(120f, 570f, 137f, 529f)
                quadTo(154f, 488f, 186f, 456f)
                lineTo(456f, 186f)
                quadTo(488f, 154f, 529f, 137f)
                quadTo(570f, 120f, 615f, 120f)
                quadTo(709f, 120f, 774.5f, 185.5f)
                quadTo(840f, 251f, 840f, 345f)
                quadTo(840f, 390f, 823f, 431f)
                quadTo(806f, 472f, 774f, 504f)
                lineTo(504f, 774f)
                quadTo(472f, 806f, 431f, 823f)
                quadTo(390f, 840f, 345f, 840f)
                close()
                moveTo(618f, 575f)
                lineTo(732f, 462f)
                quadTo(755f, 439f, 767.5f, 408.5f)
                quadTo(780f, 378f, 780f, 345f)
                quadTo(780f, 276f, 732f, 228f)
                quadTo(684f, 180f, 615f, 180f)
                quadTo(582f, 180f, 551.5f, 192.5f)
                quadTo(521f, 205f, 498f, 228f)
                lineTo(385f, 342f)
                lineTo(618f, 575f)
                close()
                moveTo(345f, 780f)
                quadTo(377f, 780f, 408f, 767.5f)
                quadTo(439f, 755f, 462f, 732f)
                lineTo(575f, 618f)
                lineTo(342f, 385f)
                lineTo(228f, 498f)
                quadTo(205f, 521f, 192.5f, 551.5f)
                quadTo(180f, 582f, 180f, 615f)
                quadTo(180f, 684f, 228f, 732f)
                quadTo(276f, 780f, 345f, 780f)
                close()
            }
        }.build()
        return _Pill!!
    }

@Suppress("ObjectPropertyName")
private var _Pill: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FireCheck: ImageVector
    get() {
        if (_FireCheck != null) {
            return _FireCheck!!
        }
        _FireCheck = ImageVector.Builder(
            name = "FireCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(662f, 880f)
                lineTo(532f, 750f)
                lineTo(574f, 707f)
                lineTo(662f, 795f)
                lineTo(837f, 620f)
                lineTo(880f, 662f)
                lineTo(662f, 880f)
                close()
                moveTo(480f, 483f)
                close()
                moveTo(477f, 780f)
                lineTo(533f, 836f)
                quadTo(520f, 838f, 507f, 839f)
                quadTo(494f, 840f, 480f, 840f)
                quadTo(346f, 840f, 253f, 747f)
                quadTo(160f, 654f, 160f, 520f)
                quadTo(160f, 392f, 246f, 273.5f)
                quadTo(332f, 155f, 480f, 80f)
                lineTo(480f, 212f)
                quadTo(480f, 246f, 503.5f, 269f)
                quadTo(527f, 292f, 561f, 292f)
                quadTo(579f, 292f, 594.5f, 284.5f)
                quadTo(610f, 277f, 622f, 262f)
                lineTo(640f, 240f)
                quadTo(714f, 282f, 757f, 357f)
                quadTo(800f, 432f, 800f, 520f)
                lineTo(740f, 520f)
                quadTo(740f, 493f, 734f, 466.5f)
                quadTo(728f, 440f, 717f, 414.5f)
                quadTo(706f, 389f, 689f, 365f)
                quadTo(672f, 341f, 651f, 320f)
                quadTo(630f, 335f, 607f, 343.5f)
                quadTo(584f, 352f, 561f, 352f)
                quadTo(500f, 352f, 460f, 310.5f)
                quadTo(420f, 269f, 420f, 206f)
                lineTo(420f, 186f)
                quadTo(328f, 252f, 274f, 342.5f)
                quadTo(220f, 433f, 220f, 520f)
                quadTo(220f, 628f, 295f, 703f)
                quadTo(370f, 778f, 477f, 780f)
                close()
            }
        }.build()
        return _FireCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FireCheck: ImageVector? = null

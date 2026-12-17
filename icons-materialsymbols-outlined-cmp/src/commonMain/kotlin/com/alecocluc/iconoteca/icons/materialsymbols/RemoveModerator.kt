package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RemoveModerator: ImageVector
    get() {
        if (_RemoveModerator != null) {
            return _RemoveModerator!!
        }
        _RemoveModerator = ImageVector.Builder(
            name = "RemoveModerator",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(743f, 665f)
                lineTo(698f, 619f)
                quadTo(718f, 584f, 729f, 529.5f)
                quadTo(740f, 475f, 740f, 436f)
                lineTo(740f, 240f)
                lineTo(480f, 144f)
                lineTo(292f, 213f)
                lineTo(246f, 167f)
                lineTo(480f, 79f)
                lineTo(800f, 198f)
                lineTo(800f, 436f)
                quadTo(800f, 495.44f, 785f, 553.72f)
                quadTo(770f, 612f, 743f, 665f)
                close()
                moveTo(810f, 903f)
                lineTo(670f, 765f)
                quadTo(626f, 809f, 580f, 837f)
                quadTo(534f, 865f, 480f, 879f)
                quadTo(337f, 840f, 248.5f, 714.57f)
                quadTo(160f, 589.14f, 160f, 436f)
                lineTo(160f, 253f)
                lineTo(55f, 148f)
                lineTo(98f, 105f)
                lineTo(853f, 860f)
                lineTo(810f, 903f)
                close()
                moveTo(426f, 520f)
                close()
                moveTo(499f, 419f)
                close()
                moveTo(480f, 817f)
                quadTo(522.07f, 802.98f, 560.54f, 777.49f)
                quadTo(599f, 752f, 628f, 722f)
                lineTo(220f, 313f)
                lineTo(220f, 436f)
                quadTo(220f, 566.1f, 293f, 672.55f)
                quadTo(366f, 779f, 480f, 817f)
                close()
            }
        }.build()
        return _RemoveModerator!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveModerator: ImageVector? = null

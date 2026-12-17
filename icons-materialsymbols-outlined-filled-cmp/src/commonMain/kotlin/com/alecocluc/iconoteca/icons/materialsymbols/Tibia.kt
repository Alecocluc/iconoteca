package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Tibia: ImageVector
    get() {
        if (_Tibia != null) {
            return _Tibia!!
        }
        _Tibia = ImageVector.Builder(
            name = "Tibia",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 368f)
                lineTo(275f, 283f)
                quadTo(258f, 266f, 249f, 244.5f)
                quadTo(240f, 223f, 240f, 199f)
                quadTo(240f, 149f, 274.5f, 114.5f)
                quadTo(309f, 80f, 358f, 80f)
                lineTo(602f, 80f)
                quadTo(651f, 80f, 684.5f, 115f)
                quadTo(718f, 150f, 718f, 199f)
                quadTo(718f, 223f, 708.5f, 245.5f)
                quadTo(699f, 268f, 682f, 285f)
                lineTo(600f, 367f)
                lineTo(600f, 589f)
                lineTo(684f, 673f)
                quadTo(701f, 690f, 710f, 712f)
                quadTo(719f, 734f, 719f, 758f)
                quadTo(719f, 809f, 684f, 844f)
                quadTo(649f, 879f, 599f, 879f)
                quadTo(575f, 879f, 553f, 870f)
                quadTo(531f, 861f, 514f, 844f)
                quadTo(507f, 837f, 498.5f, 833.5f)
                quadTo(490f, 830f, 480f, 830f)
                quadTo(470f, 830f, 461.5f, 833.5f)
                quadTo(453f, 837f, 446f, 844f)
                quadTo(429f, 861f, 407f, 870f)
                quadTo(385f, 879f, 361f, 879f)
                quadTo(310f, 879f, 274.5f, 844f)
                quadTo(239f, 809f, 239f, 758f)
                quadTo(239f, 734f, 248.5f, 712f)
                quadTo(258f, 690f, 275f, 673f)
                lineTo(360f, 590f)
                lineTo(360f, 368f)
                close()
            }
        }.build()
        return _Tibia!!
    }

@Suppress("ObjectPropertyName")
private var _Tibia: ImageVector? = null

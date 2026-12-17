package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CheckAlert: ImageVector
    get() {
        if (_CheckAlert != null) {
            return _CheckAlert!!
        }
        _CheckAlert = ImageVector.Builder(
            name = "CheckAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(378f, 628f)
                lineTo(741f, 265f)
                quadTo(750f, 256f, 762.5f, 256f)
                quadTo(775f, 256f, 784f, 265f)
                quadTo(793f, 274f, 793f, 286.5f)
                quadTo(793f, 299f, 784f, 308f)
                lineTo(399f, 693f)
                quadTo(390f, 702f, 378f, 702f)
                quadTo(366f, 702f, 357f, 693f)
                lineTo(175f, 511f)
                quadTo(166f, 502f, 166.5f, 489.5f)
                quadTo(167f, 477f, 176f, 468f)
                quadTo(185f, 459f, 197.5f, 459f)
                quadTo(210f, 459f, 219f, 468f)
                lineTo(378f, 628f)
                close()
                moveTo(588f, 863.5f)
                quadTo(532f, 808f, 532f, 730f)
                quadTo(532f, 651f, 588f, 595f)
                quadTo(644f, 539f, 722f, 539f)
                quadTo(800f, 539f, 856f, 595f)
                quadTo(912f, 651f, 912f, 730f)
                quadTo(912f, 808f, 856f, 863.5f)
                quadTo(800f, 919f, 722f, 919f)
                quadTo(644f, 919f, 588f, 863.5f)
                close()
                moveTo(722f, 843f)
                quadTo(731f, 843f, 737.5f, 837f)
                quadTo(744f, 831f, 744f, 821f)
                quadTo(744f, 811f, 737.5f, 805f)
                quadTo(731f, 799f, 722f, 799f)
                quadTo(712f, 799f, 706f, 805f)
                quadTo(700f, 811f, 700f, 821f)
                quadTo(700f, 831f, 706f, 837f)
                quadTo(712f, 843f, 722f, 843f)
                close()
                moveTo(722f, 758f)
                quadTo(730f, 758f, 734.5f, 753f)
                quadTo(739f, 748f, 739f, 740f)
                lineTo(739f, 632f)
                quadTo(739f, 624f, 734f, 619.5f)
                quadTo(729f, 615f, 721f, 615f)
                quadTo(713f, 615f, 708.5f, 620f)
                quadTo(704f, 625f, 704f, 633f)
                lineTo(704f, 741f)
                quadTo(704f, 749f, 709f, 753.5f)
                quadTo(714f, 758f, 722f, 758f)
                close()
            }
        }.build()
        return _CheckAlert!!
    }

@Suppress("ObjectPropertyName")
private var _CheckAlert: ImageVector? = null

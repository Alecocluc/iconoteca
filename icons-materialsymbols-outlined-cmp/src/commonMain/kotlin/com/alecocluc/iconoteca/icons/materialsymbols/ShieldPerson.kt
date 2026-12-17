package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldPerson: ImageVector
    get() {
        if (_ShieldPerson != null) {
            return _ShieldPerson!!
        }
        _ShieldPerson = ImageVector.Builder(
            name = "ShieldPerson",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(382.5f, 470.5f)
                quadTo(343f, 431f, 343f, 373f)
                quadTo(343f, 315f, 382.5f, 275.5f)
                quadTo(422f, 236f, 480f, 236f)
                quadTo(538f, 236f, 577.5f, 275.5f)
                quadTo(617f, 315f, 617f, 373f)
                quadTo(617f, 431f, 577.5f, 470.5f)
                quadTo(538f, 510f, 480f, 510f)
                quadTo(422f, 510f, 382.5f, 470.5f)
                close()
                moveTo(535.5f, 428.5f)
                quadTo(557f, 407f, 557f, 373f)
                quadTo(557f, 339f, 535.5f, 317.5f)
                quadTo(514f, 296f, 480f, 296f)
                quadTo(446f, 296f, 424.5f, 317.5f)
                quadTo(403f, 339f, 403f, 373f)
                quadTo(403f, 407f, 424.5f, 428.5f)
                quadTo(446f, 450f, 480f, 450f)
                quadTo(514f, 450f, 535.5f, 428.5f)
                close()
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 500f, 237.5f, 557.5f)
                quadTo(255f, 615f, 287f, 664f)
                quadTo(333f, 639f, 380.5f, 626.5f)
                quadTo(428f, 614f, 480f, 614f)
                quadTo(532f, 614f, 579.5f, 626.5f)
                quadTo(627f, 639f, 673f, 664f)
                quadTo(705f, 615f, 722.5f, 557.5f)
                quadTo(740f, 500f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                close()
                moveTo(402f, 684f)
                quadTo(363f, 694f, 325f, 714f)
                quadTo(357f, 749f, 396f, 775.5f)
                quadTo(435f, 802f, 480f, 817f)
                quadTo(525f, 802f, 564f, 775.5f)
                quadTo(603f, 749f, 635f, 714f)
                quadTo(597f, 694f, 558f, 684f)
                quadTo(519f, 674f, 480f, 674f)
                quadTo(441f, 674f, 402f, 684f)
                close()
            }
        }.build()
        return _ShieldPerson!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldPerson: ImageVector? = null

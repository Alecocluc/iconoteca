package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldWithHeart: ImageVector
    get() {
        if (_ShieldWithHeart != null) {
            return _ShieldWithHeart!!
        }
        _ShieldWithHeart = ImageVector.Builder(
            name = "ShieldWithHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 622f)
                quadTo(569f, 541f, 594.5f, 508.5f)
                quadTo(620f, 476f, 620f, 443f)
                quadTo(620f, 411f, 597.5f, 388.5f)
                quadTo(575f, 366f, 543f, 366f)
                quadTo(524f, 366f, 507.5f, 373.5f)
                quadTo(491f, 381f, 480f, 394f)
                quadTo(469f, 381f, 452.5f, 373.5f)
                quadTo(436f, 366f, 417f, 366f)
                quadTo(385f, 366f, 362.5f, 388.5f)
                quadTo(340f, 411f, 340f, 443f)
                quadTo(340f, 459f, 344.5f, 473.5f)
                quadTo(349f, 488f, 364f, 507f)
                quadTo(379f, 526f, 406.5f, 553f)
                quadTo(434f, 580f, 480f, 622f)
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
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ShieldWithHeart!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWithHeart: ImageVector? = null

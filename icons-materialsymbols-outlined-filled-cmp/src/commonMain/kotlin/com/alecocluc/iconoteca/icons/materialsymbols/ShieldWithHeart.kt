package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShieldWithHeart: ImageVector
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
                quadTo(620f, 476f, 620f, 443.05f)
                quadTo(620f, 411f, 597.25f, 388.5f)
                quadTo(574.5f, 366f, 543f, 366f)
                quadTo(524f, 366f, 507.5f, 373.5f)
                quadTo(491f, 381f, 480f, 394f)
                quadTo(469.44f, 380.87f, 452.73f, 373.44f)
                quadTo(436.02f, 366f, 416.67f, 366f)
                quadTo(385f, 366f, 362.5f, 388.75f)
                quadTo(340f, 411.5f, 340f, 443f)
                quadTo(340f, 459f, 344.43f, 473.29f)
                quadTo(348.86f, 487.59f, 363.93f, 506.79f)
                quadTo(379f, 526f, 406.43f, 553.05f)
                quadTo(433.85f, 580.11f, 480f, 622f)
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
            }
        }.build()
        return _ShieldWithHeart!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWithHeart: ImageVector? = null

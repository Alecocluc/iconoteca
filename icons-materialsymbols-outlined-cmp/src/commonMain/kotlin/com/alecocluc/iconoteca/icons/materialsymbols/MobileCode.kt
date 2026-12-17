package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileCode: ImageVector
    get() {
        if (_MobileCode != null) {
            return _MobileCode!!
        }
        _MobileCode = ImageVector.Builder(
            name = "MobileCode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 581f)
                lineTo(698f, 581f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                lineTo(435f, 860f)
                lineTo(435f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(625f, 899f)
                lineTo(495f, 770f)
                lineTo(625f, 641f)
                lineTo(667f, 683f)
                lineTo(580f, 770f)
                lineTo(667f, 857f)
                lineTo(625f, 899f)
                close()
                moveTo(789f, 899f)
                lineTo(747f, 857f)
                lineTo(834f, 770f)
                lineTo(747f, 683f)
                lineTo(789f, 641f)
                lineTo(919f, 770f)
                lineTo(789f, 899f)
                close()
            }
        }.build()
        return _MobileCode!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCode: ImageVector? = null

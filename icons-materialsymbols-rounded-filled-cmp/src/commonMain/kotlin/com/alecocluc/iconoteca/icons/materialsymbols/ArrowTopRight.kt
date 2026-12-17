package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowTopRight: ImageVector
    get() {
        if (_ArrowTopRight != null) {
            return _ArrowTopRight!!
        }
        _ArrowTopRight = ImageVector.Builder(
            name = "ArrowTopRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(686f, 385f)
                lineTo(260f, 385f)
                lineTo(260f, 770f)
                quadTo(260f, 782.75f, 251.32f, 791.37f)
                quadTo(242.65f, 800f, 229.82f, 800f)
                quadTo(217f, 800f, 208.5f, 791.37f)
                quadTo(200f, 782.75f, 200f, 770f)
                lineTo(200f, 385f)
                quadTo(200f, 360.25f, 217.63f, 342.62f)
                quadTo(235.25f, 325f, 260f, 325f)
                lineTo(685f, 325f)
                lineTo(544f, 184f)
                quadTo(535f, 175f, 535f, 163f)
                quadTo(535f, 151f, 544.05f, 142f)
                quadTo(553.11f, 133f, 565.55f, 133f)
                quadTo(578f, 133f, 587f, 142f)
                lineTo(779f, 336f)
                quadTo(784f, 341f, 786f, 346.13f)
                quadTo(788f, 351.27f, 788f, 357.13f)
                quadTo(788f, 363f, 786f, 368f)
                quadTo(784f, 373f, 779f, 378f)
                lineTo(588f, 569f)
                quadTo(579f, 578f, 567f, 577.5f)
                quadTo(555f, 577f, 545.61f, 568f)
                quadTo(537f, 559f, 537f, 546.5f)
                quadTo(537f, 534f, 546f, 525f)
                lineTo(686f, 385f)
                close()
            }
        }.build()
        return _ArrowTopRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTopRight: ImageVector? = null

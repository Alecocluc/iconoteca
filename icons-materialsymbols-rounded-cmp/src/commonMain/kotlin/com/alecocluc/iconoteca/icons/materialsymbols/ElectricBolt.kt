package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ElectricBolt: ImageVector
    get() {
        if (_ElectricBolt != null) {
            return _ElectricBolt!!
        }
        _ElectricBolt = ImageVector.Builder(
            name = "ElectricBolt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(457f, 574f)
                lineTo(185f, 542f)
                quadTo(166f, 540f, 160f, 521.5f)
                quadTo(154f, 503f, 168f, 490f)
                lineTo(608f, 86f)
                quadTo(612f, 83f, 616.5f, 81f)
                quadTo(621f, 79f, 630f, 79f)
                quadTo(645f, 79f, 653f, 91.5f)
                quadTo(661f, 104f, 653f, 117f)
                lineTo(503f, 386f)
                lineTo(775f, 418f)
                quadTo(794f, 420f, 800f, 438.5f)
                quadTo(806f, 457f, 792f, 470f)
                lineTo(352f, 874f)
                quadTo(348f, 877f, 343.5f, 879f)
                quadTo(339f, 881f, 330f, 881f)
                quadTo(315f, 881f, 307f, 868.5f)
                quadTo(299f, 856f, 307f, 843f)
                lineTo(457f, 574f)
                close()
                moveTo(453f, 694f)
                lineTo(705f, 471f)
                lineTo(408f, 435f)
                lineTo(507f, 266f)
                lineTo(254f, 490f)
                lineTo(551f, 525f)
                lineTo(453f, 694f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ElectricBolt!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricBolt: ImageVector? = null

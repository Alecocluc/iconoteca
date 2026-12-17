package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Brightness3: ImageVector
    get() {
        if (_Brightness3 != null) {
            return _Brightness3!!
        }
        _Brightness3 = ImageVector.Builder(
            name = "Brightness3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(476f, 799f)
                quadTo(578f, 762f, 639f, 674.5f)
                quadTo(700f, 587f, 700f, 478.5f)
                quadTo(700f, 370f, 638f, 282.5f)
                quadTo(576f, 195f, 474f, 158f)
                quadTo(528f, 227f, 553f, 309.2f)
                quadTo(578f, 391.4f, 578f, 478.7f)
                quadTo(578f, 566f, 554f, 648f)
                quadTo(530f, 730f, 476f, 799f)
                close()
                moveTo(368f, 879f)
                quadTo(346.54f, 879f, 325.77f, 877f)
                quadTo(305f, 875f, 285f, 872f)
                quadTo(400f, 825f, 459f, 715.5f)
                quadTo(518f, 606f, 518f, 479f)
                quadTo(518f, 352f, 459f, 242.5f)
                quadTo(400f, 133f, 285f, 86f)
                quadTo(305f, 81f, 325.5f, 80f)
                quadTo(346f, 79f, 366f, 79f)
                quadTo(447.91f, 79f, 519.96f, 110.5f)
                quadTo(592f, 142f, 645f, 196.5f)
                quadTo(698f, 251f, 729f, 323.53f)
                quadTo(760f, 396.06f, 760f, 478.53f)
                quadTo(760f, 561f, 729.5f, 634f)
                quadTo(699f, 707f, 645.96f, 761.32f)
                quadTo(592.92f, 815.63f, 521.22f, 847.32f)
                quadTo(449.52f, 879f, 368f, 879f)
                close()
                moveTo(578f, 479f)
                close()
            }
        }.build()
        return _Brightness3!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness3: ImageVector? = null

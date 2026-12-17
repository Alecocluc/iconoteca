package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Brightness3: ImageVector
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
                quadTo(700f, 587f, 700f, 479f)
                quadTo(700f, 370f, 638f, 282.5f)
                quadTo(576f, 195f, 474f, 158f)
                quadTo(528f, 227f, 553f, 309f)
                quadTo(578f, 391f, 578f, 479f)
                quadTo(578f, 566f, 554f, 648f)
                quadTo(530f, 730f, 476f, 799f)
                close()
                moveTo(645f, 197f)
                quadTo(701f, 254f, 730.5f, 326.5f)
                quadTo(760f, 399f, 760f, 479f)
                quadTo(760f, 559f, 730.5f, 631.5f)
                quadTo(701f, 704f, 645f, 761f)
                quadTo(591f, 817f, 521.5f, 847.5f)
                quadTo(452f, 878f, 366f, 878f)
                quadTo(356f, 878f, 349.5f, 871f)
                quadTo(343f, 864f, 343f, 854f)
                quadTo(343f, 847f, 346.5f, 841f)
                quadTo(350f, 835f, 356f, 832f)
                quadTo(439f, 771f, 478.5f, 676.5f)
                quadTo(518f, 582f, 518f, 479f)
                quadTo(518f, 376f, 478.5f, 281.5f)
                quadTo(439f, 187f, 356f, 126f)
                quadTo(350f, 123f, 346.5f, 117f)
                quadTo(343f, 111f, 343f, 104f)
                quadTo(343f, 94f, 349.5f, 87f)
                quadTo(356f, 80f, 366f, 80f)
                quadTo(452f, 80f, 521.5f, 110.5f)
                quadTo(591f, 141f, 645f, 197f)
                close()
                moveTo(578f, 479f)
                close()
            }
        }.build()
        return _Brightness3!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness3: ImageVector? = null

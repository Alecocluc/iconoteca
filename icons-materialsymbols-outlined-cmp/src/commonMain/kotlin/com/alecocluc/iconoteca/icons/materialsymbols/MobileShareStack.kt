package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileShareStack: ImageVector
    get() {
        if (_MobileShareStack != null) {
            return _MobileShareStack!!
        }
        _MobileShareStack = ImageVector.Builder(
            name = "MobileShareStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 920f)
                quadTo(196f, 920f, 178f, 902f)
                quadTo(160f, 884f, 160f, 860f)
                lineTo(160f, 205f)
                lineTo(220f, 205f)
                lineTo(220f, 860f)
                lineTo(707f, 860f)
                lineTo(707f, 920f)
                lineTo(220f, 920f)
                close()
                moveTo(740f, 700f)
                lineTo(740f, 100f)
                lineTo(381f, 100f)
                lineTo(381f, 700f)
                lineTo(740f, 700f)
                close()
                moveTo(381f, 700f)
                lineTo(381f, 100f)
                lineTo(381f, 700f)
                close()
                moveTo(800f, 100f)
                lineTo(800f, 206f)
                quadTo(815f, 208f, 823.5f, 220.58f)
                quadTo(832f, 233.16f, 832f, 249f)
                lineTo(832f, 303f)
                quadTo(832f, 319.23f, 823.5f, 332.11f)
                quadTo(815f, 345f, 800f, 347f)
                lineTo(800f, 700f)
                quadTo(800f, 724.75f, 782.38f, 742.37f)
                quadTo(764.75f, 760f, 740f, 760f)
                lineTo(381f, 760f)
                quadTo(356.25f, 760f, 338.63f, 742.37f)
                quadTo(321f, 724.75f, 321f, 700f)
                lineTo(321f, 100f)
                quadTo(321f, 75.25f, 338.63f, 57.62f)
                quadTo(356.25f, 40f, 381f, 40f)
                lineTo(740f, 40f)
                quadTo(764.75f, 40f, 782.38f, 57.62f)
                quadTo(800f, 75.25f, 800f, 100f)
                close()
                moveTo(428f, 528f)
                lineTo(479f, 528f)
                lineTo(479f, 450f)
                lineTo(596f, 450f)
                lineTo(555f, 492f)
                lineTo(591f, 528f)
                lineTo(694f, 425f)
                lineTo(591f, 322f)
                lineTo(555f, 358f)
                lineTo(596f, 399f)
                lineTo(465f, 399f)
                quadTo(448f, 399f, 438f, 408.5f)
                quadTo(428f, 418f, 428f, 435.48f)
                lineTo(428f, 528f)
                close()
            }
        }.build()
        return _MobileShareStack!!
    }

@Suppress("ObjectPropertyName")
private var _MobileShareStack: ImageVector? = null

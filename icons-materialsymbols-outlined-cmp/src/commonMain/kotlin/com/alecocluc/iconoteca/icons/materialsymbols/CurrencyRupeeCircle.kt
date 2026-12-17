package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CurrencyRupeeCircle: ImageVector
    get() {
        if (_CurrencyRupeeCircle != null) {
            return _CurrencyRupeeCircle!!
        }
        _CurrencyRupeeCircle = ImageVector.Builder(
            name = "CurrencyRupeeCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(531f, 700f)
                lineTo(616f, 700f)
                lineTo(616f, 697f)
                lineTo(453f, 522f)
                lineTo(454f, 519f)
                lineTo(459f, 519f)
                quadTo(512f, 519f, 550.5f, 489f)
                quadTo(589f, 459f, 597f, 409f)
                lineTo(636f, 409f)
                lineTo(636f, 362f)
                lineTo(596f, 362f)
                quadTo(593f, 347f, 586f, 333f)
                quadTo(579f, 319f, 570f, 307f)
                lineTo(636f, 307f)
                lineTo(636f, 260f)
                lineTo(324f, 260f)
                lineTo(324f, 307f)
                lineTo(456f, 307f)
                quadTo(490f, 307f, 509.5f, 322f)
                quadTo(529f, 337f, 536f, 362f)
                lineTo(324f, 362f)
                lineTo(324f, 409f)
                lineTo(536f, 409f)
                quadTo(531f, 435f, 510.5f, 451.5f)
                quadTo(490f, 468f, 453f, 468f)
                lineTo(367f, 468f)
                lineTo(367f, 522f)
                lineTo(531f, 700f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _CurrencyRupeeCircle!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRupeeCircle: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Android: ImageVector
    get() {
        if (_Android != null) {
            return _Android!!
        }
        _Android = ImageVector.Builder(
            name = "Android",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 720f)
                quadTo(50f, 615f, 104f, 529f)
                quadTo(158f, 443f, 243f, 389f)
                lineTo(166f, 260f)
                quadTo(157f, 246f, 161.5f, 230f)
                quadTo(166f, 214f, 180f, 206f)
                quadTo(194f, 197f, 210f, 201f)
                quadTo(226f, 205f, 234f, 219f)
                lineTo(314f, 352f)
                quadTo(352f, 336f, 393.5f, 328f)
                quadTo(435f, 320f, 480f, 320f)
                quadTo(525f, 320f, 566.5f, 328f)
                quadTo(608f, 336f, 646f, 352f)
                lineTo(726f, 219f)
                quadTo(734f, 205f, 750f, 201f)
                quadTo(766f, 197f, 780f, 206f)
                quadTo(794f, 214f, 798f, 230f)
                quadTo(802f, 246f, 794f, 260f)
                lineTo(717f, 389f)
                quadTo(802f, 443f, 856f, 529f)
                quadTo(910f, 615f, 920f, 720f)
                lineTo(40f, 720f)
                close()
                moveTo(720.5f, 568.5f)
                quadTo(722f, 551f, 711f, 534f)
                quadTo(700f, 517f, 684f, 512f)
                quadTo(668f, 507f, 655f, 516f)
                quadTo(642f, 525f, 640f, 542f)
                quadTo(638f, 559f, 649f, 576f)
                quadTo(660f, 593f, 676.5f, 598.5f)
                quadTo(693f, 604f, 706f, 595f)
                quadTo(719f, 586f, 720.5f, 568.5f)
                close()
                moveTo(284f, 598f)
                quadTo(300f, 593f, 311f, 576f)
                quadTo(322f, 559f, 320.5f, 541.5f)
                quadTo(319f, 524f, 306f, 515f)
                quadTo(293f, 506f, 276.5f, 511.5f)
                quadTo(260f, 517f, 249f, 534f)
                quadTo(238f, 551f, 240f, 568f)
                quadTo(242f, 585f, 255f, 594f)
                quadTo(268f, 603f, 284f, 598f)
                close()
            }
        }.build()
        return _Android!!
    }

@Suppress("ObjectPropertyName")
private var _Android: ImageVector? = null

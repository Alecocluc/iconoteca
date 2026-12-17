package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Voicemail: ImageVector
    get() {
        if (_Voicemail != null) {
            return _Voicemail!!
        }
        _Voicemail = ImageVector.Builder(
            name = "Voicemail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 640f)
                quadTo(176f, 640f, 123.5f, 587.5f)
                quadTo(71f, 535f, 71f, 460f)
                quadTo(71f, 385f, 123.5f, 332.5f)
                quadTo(176f, 280f, 251f, 280f)
                quadTo(326f, 280f, 378.5f, 332.5f)
                quadTo(431f, 385f, 431f, 460f)
                quadTo(431f, 493.66f, 417.5f, 524.83f)
                quadTo(404f, 556f, 381f, 580f)
                lineTo(580f, 580f)
                quadTo(557f, 555f, 543.5f, 524.5f)
                quadTo(530f, 494f, 530f, 460f)
                quadTo(530f, 385f, 582.5f, 332.5f)
                quadTo(635f, 280f, 710f, 280f)
                quadTo(785f, 280f, 838f, 332.5f)
                quadTo(891f, 385f, 891f, 460f)
                quadTo(891f, 535f, 838.21f, 587.5f)
                quadTo(785.42f, 640f, 710f, 640f)
                lineTo(251f, 640f)
                close()
                moveTo(251f, 580f)
                quadTo(301.4f, 580f, 336.2f, 545f)
                quadTo(371f, 510f, 371f, 460f)
                quadTo(371f, 410f, 336.2f, 375f)
                quadTo(301.4f, 340f, 251f, 340f)
                quadTo(200.6f, 340f, 165.8f, 375f)
                quadTo(131f, 410f, 131f, 460f)
                quadTo(131f, 510f, 165.8f, 545f)
                quadTo(200.6f, 580f, 251f, 580f)
                close()
                moveTo(710f, 580f)
                quadTo(760.4f, 580f, 795.2f, 545f)
                quadTo(830f, 510f, 830f, 460f)
                quadTo(830f, 410f, 795.2f, 375f)
                quadTo(760.4f, 340f, 710f, 340f)
                quadTo(659.6f, 340f, 624.8f, 375f)
                quadTo(590f, 410f, 590f, 460f)
                quadTo(590f, 510f, 624.8f, 545f)
                quadTo(659.6f, 580f, 710f, 580f)
                close()
            }
        }.build()
        return _Voicemail!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail: ImageVector? = null

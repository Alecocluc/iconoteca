package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SettingsInputHdmi: ImageVector
    get() {
        if (_SettingsInputHdmi != null) {
            return _SettingsInputHdmi!!
        }
        _SettingsInputHdmi = ImageVector.Builder(
            name = "SettingsInputHdmi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 880f)
                quadTo(355f, 880f, 337.5f, 862.5f)
                quadTo(320f, 845f, 320f, 820f)
                lineTo(320f, 760f)
                lineTo(206f, 534f)
                quadTo(203f, 528f, 201.5f, 521f)
                quadTo(200f, 514f, 200f, 507f)
                lineTo(200f, 340f)
                quadTo(200f, 322f, 211.5f, 306.5f)
                quadTo(223f, 291f, 240f, 284f)
                lineTo(240f, 140f)
                quadTo(240f, 117f, 258.5f, 98.5f)
                quadTo(277f, 80f, 300f, 80f)
                lineTo(660f, 80f)
                quadTo(683f, 80f, 701.5f, 98.5f)
                quadTo(720f, 117f, 720f, 140f)
                lineTo(720f, 284f)
                quadTo(737f, 291f, 748.5f, 306.5f)
                quadTo(760f, 322f, 760f, 340f)
                lineTo(760f, 507f)
                quadTo(760f, 514f, 758.5f, 521f)
                quadTo(757f, 528f, 754f, 534f)
                lineTo(640f, 760f)
                lineTo(640f, 820f)
                quadTo(640f, 845f, 622.5f, 862.5f)
                quadTo(605f, 880f, 580f, 880f)
                lineTo(380f, 880f)
                close()
                moveTo(300f, 280f)
                lineTo(398f, 280f)
                lineTo(398f, 215f)
                quadTo(398f, 208f, 403f, 203f)
                quadTo(408f, 198f, 415f, 198f)
                quadTo(422f, 198f, 427f, 203f)
                quadTo(432f, 208f, 432f, 215f)
                lineTo(432f, 280f)
                lineTo(528f, 280f)
                lineTo(528f, 215f)
                quadTo(528f, 208f, 533f, 203f)
                quadTo(538f, 198f, 545f, 198f)
                quadTo(552f, 198f, 557f, 203f)
                quadTo(562f, 208f, 562f, 215f)
                lineTo(562f, 280f)
                lineTo(660f, 280f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 280f)
                close()
            }
        }.build()
        return _SettingsInputHdmi!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsInputHdmi: ImageVector? = null

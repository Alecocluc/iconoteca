package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Passkey: ImageVector
    get() {
        if (_Passkey != null) {
            return _Passkey!!
        }
        _Passkey = ImageVector.Builder(
            name = "Passkey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 706f)
                quadTo(120f, 668f, 139f, 641f)
                quadTo(158f, 614f, 188f, 600f)
                quadTo(255f, 570f, 316.5f, 555f)
                quadTo(378f, 540f, 440f, 540f)
                quadTo(466f, 540f, 490.5f, 542.5f)
                quadTo(515f, 545f, 541f, 550f)
                quadTo(536f, 608f, 562.5f, 659.5f)
                quadTo(589f, 711f, 640f, 740f)
                lineTo(640f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(760f, 947f)
                lineTo(700f, 887f)
                lineTo(700f, 701f)
                quadTo(656f, 688f, 628f, 651.5f)
                quadTo(600f, 615f, 600f, 567f)
                quadTo(600f, 509f, 641f, 468f)
                quadTo(682f, 427f, 740f, 427f)
                quadTo(798f, 427f, 839f, 468f)
                quadTo(880f, 509f, 880f, 567f)
                quadTo(880f, 612f, 854.5f, 647f)
                quadTo(829f, 682f, 790f, 697f)
                lineTo(840f, 747f)
                lineTo(780f, 807f)
                lineTo(840f, 867f)
                lineTo(760f, 947f)
                close()
                moveTo(440f, 460f)
                quadTo(377f, 460f, 333.5f, 416.5f)
                quadTo(290f, 373f, 290f, 310f)
                quadTo(290f, 247f, 333.5f, 203.5f)
                quadTo(377f, 160f, 440f, 160f)
                quadTo(503f, 160f, 546.5f, 203.5f)
                quadTo(590f, 247f, 590f, 310f)
                quadTo(590f, 373f, 546.5f, 416.5f)
                quadTo(503f, 460f, 440f, 460f)
                close()
                moveTo(768.5f, 575.5f)
                quadTo(780f, 564f, 780f, 547f)
                quadTo(780f, 530f, 768.5f, 518.5f)
                quadTo(757f, 507f, 740f, 507f)
                quadTo(723f, 507f, 711.5f, 518.5f)
                quadTo(700f, 530f, 700f, 547f)
                quadTo(700f, 564f, 711.5f, 575.5f)
                quadTo(723f, 587f, 740f, 587f)
                quadTo(757f, 587f, 768.5f, 575.5f)
                close()
            }
        }.build()
        return _Passkey!!
    }

@Suppress("ObjectPropertyName")
private var _Passkey: ImageVector? = null

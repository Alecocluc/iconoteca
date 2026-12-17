package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StopScreenShare: ImageVector
    get() {
        if (_StopScreenShare != null) {
            return _StopScreenShare!!
        }
        _StopScreenShare = ImageVector.Builder(
            name = "StopScreenShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 835f)
                lineTo(70f, 835f)
                quadTo(57f, 835f, 48.5f, 826.5f)
                quadTo(40f, 818f, 40f, 805f)
                quadTo(40f, 792f, 48.5f, 783.5f)
                quadTo(57f, 775f, 70f, 775f)
                lineTo(680f, 775f)
                lineTo(634f, 729f)
                lineTo(147f, 729f)
                quadTo(123f, 729f, 105f, 711f)
                quadTo(87f, 693f, 87f, 669f)
                lineTo(87f, 182f)
                lineTo(53f, 148f)
                quadTo(44f, 139f, 44f, 126.5f)
                quadTo(44f, 114f, 53f, 105f)
                quadTo(62f, 96f, 74.5f, 96f)
                quadTo(87f, 96f, 96f, 105f)
                lineTo(859f, 868f)
                quadTo(868f, 877f, 868f, 889f)
                quadTo(868f, 901f, 859f, 910f)
                quadTo(850f, 919f, 837.5f, 919f)
                quadTo(825f, 919f, 816f, 910f)
                lineTo(740f, 835f)
                close()
                moveTo(393f, 488f)
                lineTo(342f, 437f)
                quadTo(337f, 448f, 335f, 460.5f)
                quadTo(333f, 473f, 333f, 483f)
                lineTo(333f, 543f)
                quadTo(333f, 556f, 341.5f, 564.5f)
                quadTo(350f, 573f, 363f, 573f)
                quadTo(376f, 573f, 384.5f, 564.5f)
                quadTo(393f, 556f, 393f, 543f)
                lineTo(393f, 488f)
                close()
                moveTo(805f, 729f)
                lineTo(552f, 475f)
                lineTo(619f, 408f)
                quadTo(624f, 403f, 624f, 397f)
                quadTo(624f, 391f, 619f, 386f)
                lineTo(543f, 310f)
                quadTo(539f, 306f, 534.5f, 308f)
                quadTo(530f, 310f, 530f, 315f)
                lineTo(530f, 367f)
                lineTo(444f, 367f)
                lineTo(202f, 126f)
                lineTo(814f, 126f)
                quadTo(838f, 126f, 856f, 144f)
                quadTo(874f, 162f, 874f, 186f)
                lineTo(874f, 669f)
                quadTo(874f, 695f, 854f, 713f)
                quadTo(834f, 731f, 805f, 729f)
                close()
            }
        }.build()
        return _StopScreenShare!!
    }

@Suppress("ObjectPropertyName")
private var _StopScreenShare: ImageVector? = null

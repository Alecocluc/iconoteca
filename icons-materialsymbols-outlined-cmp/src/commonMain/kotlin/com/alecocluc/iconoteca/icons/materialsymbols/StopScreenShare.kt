package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StopScreenShare: ImageVector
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
                moveTo(552f, 475f)
                lineTo(444f, 367f)
                lineTo(530f, 367f)
                lineTo(530f, 297f)
                lineTo(630f, 397f)
                lineTo(552f, 475f)
                close()
                moveTo(805f, 729f)
                lineTo(745f, 669f)
                lineTo(814f, 669f)
                lineTo(814f, 186f)
                lineTo(262f, 186f)
                lineTo(202f, 126f)
                lineTo(814f, 126f)
                quadTo(838f, 126f, 856f, 144f)
                quadTo(874f, 162f, 874f, 186f)
                lineTo(874f, 669f)
                quadTo(874f, 695f, 854f, 713f)
                quadTo(834f, 731f, 805f, 729f)
                close()
                moveTo(837f, 932f)
                lineTo(740f, 835f)
                lineTo(40f, 835f)
                lineTo(40f, 775f)
                lineTo(680f, 775f)
                lineTo(634f, 729f)
                lineTo(147f, 729f)
                quadTo(123f, 729f, 105f, 711f)
                quadTo(87f, 693f, 87f, 669f)
                lineTo(87f, 182f)
                lineTo(32f, 127f)
                lineTo(75f, 84f)
                lineTo(880f, 889f)
                lineTo(837f, 932f)
                close()
                moveTo(393f, 488f)
                lineTo(393f, 573f)
                lineTo(333f, 573f)
                lineTo(333f, 483f)
                quadTo(333f, 473f, 335f, 460.5f)
                quadTo(337f, 448f, 342f, 437.47f)
                lineTo(147f, 242f)
                lineTo(147f, 669f)
                lineTo(574f, 669f)
                lineTo(393f, 488f)
                close()
                moveTo(504f, 427f)
                close()
                moveTo(361f, 455f)
                close()
            }
        }.build()
        return _StopScreenShare!!
    }

@Suppress("ObjectPropertyName")
private var _StopScreenShare: ImageVector? = null

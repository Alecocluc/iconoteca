package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AirlineSeatFlatAngled: ImageVector
    get() {
        if (_AirlineSeatFlatAngled != null) {
            return _AirlineSeatFlatAngled!!
        }
        _AirlineSeatFlatAngled = ImageVector.Builder(
            name = "AirlineSeatFlatAngled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367f, 509f)
                lineTo(463f, 246f)
                lineTo(809f, 372f)
                quadTo(868f, 393f, 894f, 449.5f)
                quadTo(920f, 506f, 899f, 566f)
                lineTo(855f, 687f)
                lineTo(367f, 509f)
                close()
                moveTo(499f, 323f)
                quadTo(491f, 346f, 483.5f, 366.5f)
                quadTo(476f, 387f, 468f, 409f)
                lineTo(444f, 473f)
                lineTo(499f, 323f)
                close()
                moveTo(63f, 526f)
                lineTo(83f, 470f)
                lineTo(835f, 743f)
                lineTo(815f, 800f)
                lineTo(63f, 526f)
                close()
                moveTo(173f, 427f)
                quadTo(138f, 392f, 138f, 342f)
                quadTo(138f, 292f, 173f, 257f)
                quadTo(208f, 222f, 258f, 222f)
                quadTo(308f, 222f, 343f, 257f)
                quadTo(378f, 292f, 378f, 342f)
                quadTo(378f, 392f, 343f, 427f)
                quadTo(308f, 462f, 258f, 462f)
                quadTo(208f, 462f, 173f, 427f)
                close()
                moveTo(300.5f, 384.5f)
                quadTo(318f, 367f, 318f, 342f)
                quadTo(318f, 317f, 300.5f, 299.5f)
                quadTo(283f, 282f, 258f, 282f)
                quadTo(233f, 282f, 215.5f, 299.25f)
                quadTo(198f, 316.5f, 198f, 342f)
                quadTo(198f, 367.5f, 215.5f, 384.75f)
                quadTo(233f, 402f, 258f, 402f)
                quadTo(283f, 402f, 300.5f, 384.5f)
                close()
                moveTo(444f, 473f)
                lineTo(819f, 610f)
                lineTo(843f, 545f)
                quadTo(856f, 510f, 839.5f, 475.5f)
                quadTo(823f, 441f, 788f, 428f)
                lineTo(499f, 323f)
                lineTo(444f, 473f)
                close()
                moveTo(258f, 342f)
                close()
            }
        }.build()
        return _AirlineSeatFlatAngled!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatFlatAngled: ImageVector? = null

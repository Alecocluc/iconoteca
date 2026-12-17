package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RotateAuto: ImageVector
    get() {
        if (_RotateAuto != null) {
            return _RotateAuto!!
        }
        _RotateAuto = ImageVector.Builder(
            name = "RotateAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 655f)
                lineTo(365f, 655f)
                lineTo(402f, 546f)
                lineTo(561f, 546f)
                lineTo(599f, 655f)
                lineTo(652f, 655f)
                lineTo(505f, 263f)
                lineTo(457f, 263f)
                lineTo(310f, 655f)
                close()
                moveTo(417f, 498f)
                lineTo(478f, 335f)
                lineTo(483f, 335f)
                lineTo(545f, 498f)
                lineTo(417f, 498f)
                close()
                moveTo(480f, 880f)
                quadTo(392f, 880f, 316f, 845f)
                quadTo(240f, 810f, 185.5f, 751f)
                quadTo(131f, 692f, 102.5f, 613f)
                quadTo(74f, 534f, 81f, 447f)
                lineTo(142f, 447f)
                quadTo(135f, 522f, 158f, 589.5f)
                quadTo(181f, 657f, 227.5f, 708.5f)
                quadTo(274f, 760f, 339f, 790.5f)
                quadTo(404f, 821f, 480f, 821f)
                quadTo(622f, 821f, 721f, 722f)
                quadTo(820f, 623f, 820f, 481f)
                quadTo(820f, 339f, 721f, 240f)
                quadTo(622f, 141f, 480f, 141f)
                quadTo(380f, 141f, 299.5f, 192.5f)
                quadTo(219f, 244f, 177f, 327f)
                lineTo(306f, 327f)
                lineTo(306f, 387f)
                lineTo(80f, 387f)
                lineTo(80f, 160f)
                lineTo(140f, 160f)
                lineTo(140f, 269f)
                quadTo(194f, 183f, 282.5f, 131.5f)
                quadTo(371f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _RotateAuto!!
    }

@Suppress("ObjectPropertyName")
private var _RotateAuto: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FastRewind: ImageVector
    get() {
        if (_FastRewind != null) {
            return _FastRewind!!
        }
        _FastRewind = ImageVector.Builder(
            name = "FastRewind",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(807f, 687f)
                lineTo(544f, 505f)
                quadTo(537f, 500f, 534f, 493.5f)
                quadTo(531f, 487f, 531f, 480f)
                quadTo(531f, 473f, 534f, 466.5f)
                quadTo(537f, 460f, 544f, 455f)
                lineTo(807f, 273f)
                quadTo(811f, 270f, 815f, 268.5f)
                quadTo(819f, 267f, 824f, 267f)
                quadTo(836f, 267f, 845f, 275f)
                quadTo(854f, 283f, 854f, 297f)
                lineTo(854f, 663f)
                quadTo(854f, 677f, 845f, 685f)
                quadTo(836f, 693f, 824f, 693f)
                quadTo(819f, 693f, 815f, 691.5f)
                quadTo(811f, 690f, 807f, 687f)
                close()
                moveTo(405f, 687f)
                lineTo(142f, 505f)
                quadTo(135f, 500f, 132f, 493.5f)
                quadTo(129f, 487f, 129f, 480f)
                quadTo(129f, 473f, 132f, 466.5f)
                quadTo(135f, 460f, 142f, 455f)
                lineTo(405f, 273f)
                quadTo(409f, 270f, 413f, 268.5f)
                quadTo(417f, 267f, 422f, 267f)
                quadTo(434f, 267f, 443f, 275f)
                quadTo(452f, 283f, 452f, 297f)
                lineTo(452f, 663f)
                quadTo(452f, 677f, 443f, 685f)
                quadTo(434f, 693f, 422f, 693f)
                quadTo(417f, 693f, 413f, 691.5f)
                quadTo(409f, 690f, 405f, 687f)
                close()
                moveTo(392f, 480f)
                close()
                moveTo(794f, 480f)
                close()
                moveTo(392f, 605f)
                lineTo(392f, 355f)
                lineTo(211f, 480f)
                lineTo(392f, 605f)
                close()
                moveTo(794f, 605f)
                lineTo(794f, 355f)
                lineTo(613f, 480f)
                lineTo(794f, 605f)
                close()
            }
        }.build()
        return _FastRewind!!
    }

@Suppress("ObjectPropertyName")
private var _FastRewind: ImageVector? = null

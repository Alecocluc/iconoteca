package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SignalCellularNodata: ImageVector
    get() {
        if (_SignalCellularNodata != null) {
            return _SignalCellularNodata!!
        }
        _SignalCellularNodata = ImageVector.Builder(
            name = "SignalCellularNodata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(697f, 825f)
                quadTo(688f, 833f, 676f, 833.5f)
                quadTo(664f, 834f, 655f, 825f)
                quadTo(646f, 816f, 646f, 804f)
                quadTo(646f, 792f, 655f, 783f)
                lineTo(718f, 720f)
                lineTo(655f, 657f)
                quadTo(646f, 648f, 646f, 636f)
                quadTo(646f, 624f, 655f, 615f)
                quadTo(664f, 606f, 676f, 606f)
                quadTo(688f, 606f, 697f, 615f)
                lineTo(760f, 678f)
                lineTo(823f, 615f)
                quadTo(832f, 606f, 844f, 606f)
                quadTo(856f, 606f, 865f, 615f)
                quadTo(874f, 624f, 873.5f, 636f)
                quadTo(873f, 648f, 865f, 657f)
                lineTo(803f, 720f)
                lineTo(865f, 783f)
                quadTo(873f, 792f, 873.5f, 804f)
                quadTo(874f, 816f, 865f, 825f)
                quadTo(856f, 834f, 844f, 833.5f)
                quadTo(832f, 833f, 823f, 825f)
                lineTo(760f, 763f)
                lineTo(697f, 825f)
                close()
                moveTo(152f, 880f)
                quadTo(138f, 880f, 130f, 870.5f)
                quadTo(122f, 861f, 122f, 850f)
                quadTo(122f, 845f, 124f, 839.5f)
                quadTo(126f, 834f, 131f, 829f)
                lineTo(829f, 131f)
                quadTo(834f, 126f, 839.5f, 124f)
                quadTo(845f, 122f, 850f, 122f)
                quadTo(861f, 122f, 870.5f, 130f)
                quadTo(880f, 138f, 880f, 152f)
                lineTo(880f, 508f)
                quadTo(880f, 522f, 868.5f, 529f)
                quadTo(857f, 536f, 844f, 531f)
                quadTo(826f, 524f, 808f, 520.5f)
                quadTo(790f, 517f, 770f, 517f)
                quadTo(681f, 517f, 619f, 579f)
                quadTo(557f, 641f, 557f, 730f)
                quadTo(557f, 761f, 565.5f, 790f)
                quadTo(574f, 819f, 591f, 845f)
                quadTo(599f, 856f, 593f, 868f)
                quadTo(587f, 880f, 574f, 880f)
                lineTo(152f, 880f)
                close()
            }
        }.build()
        return _SignalCellularNodata!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularNodata: ImageVector? = null

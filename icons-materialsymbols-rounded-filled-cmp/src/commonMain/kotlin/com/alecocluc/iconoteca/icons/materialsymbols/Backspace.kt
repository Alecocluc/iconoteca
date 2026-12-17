package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Backspace: ImageVector
    get() {
        if (_Backspace != null) {
            return _Backspace!!
        }
        _Backspace = ImageVector.Builder(
            name = "Backspace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 522f)
                lineTo(651f, 613f)
                quadTo(660f, 622f, 672f, 622f)
                quadTo(684f, 622f, 693f, 613f)
                quadTo(702f, 604f, 702f, 591.5f)
                quadTo(702f, 579f, 693f, 570f)
                lineTo(602f, 480f)
                lineTo(692f, 390f)
                quadTo(701f, 381f, 701f, 369f)
                quadTo(701f, 357f, 692f, 348f)
                quadTo(683f, 339f, 670.5f, 339f)
                quadTo(658f, 339f, 649f, 348f)
                lineTo(560f, 438f)
                lineTo(469f, 347f)
                quadTo(460f, 338f, 448f, 338f)
                quadTo(436f, 338f, 427f, 347f)
                quadTo(418f, 356f, 418f, 368.5f)
                quadTo(418f, 381f, 427f, 390f)
                lineTo(518f, 480f)
                lineTo(427f, 570f)
                quadTo(418f, 579f, 418f, 591f)
                quadTo(418f, 603f, 427f, 612f)
                quadTo(436f, 621f, 448.5f, 621f)
                quadTo(461f, 621f, 470f, 612f)
                lineTo(560f, 522f)
                close()
                moveTo(350f, 800f)
                quadTo(336f, 800f, 323f, 793.5f)
                quadTo(310f, 787f, 302f, 776f)
                lineTo(107f, 516f)
                quadTo(95f, 500f, 95f, 480f)
                quadTo(95f, 460f, 107f, 444f)
                lineTo(301f, 184f)
                quadTo(309f, 173f, 322f, 166.5f)
                quadTo(335f, 160f, 349f, 160f)
                lineTo(821f, 160f)
                quadTo(846f, 160f, 863.5f, 177.5f)
                quadTo(881f, 195f, 881f, 220f)
                lineTo(881f, 740f)
                quadTo(881f, 765f, 863.5f, 782.5f)
                quadTo(846f, 800f, 821f, 800f)
                lineTo(350f, 800f)
                close()
            }
        }.build()
        return _Backspace!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace: ImageVector? = null

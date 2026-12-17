package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NearMeDisabled: ImageVector
    get() {
        if (_NearMeDisabled != null) {
            return _NearMeDisabled!!
        }
        _NearMeDisabled = ImageVector.Builder(
            name = "NearMeDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(527f, 840f)
                lineTo(413f, 547f)
                lineTo(120f, 433f)
                lineTo(120f, 390f)
                lineTo(337f, 309f)
                lineTo(118f, 90f)
                lineTo(161f, 47f)
                lineTo(913f, 799f)
                lineTo(870f, 842f)
                lineTo(651f, 623f)
                lineTo(570f, 840f)
                lineTo(527f, 840f)
                close()
                moveTo(698f, 498f)
                lineTo(650f, 450f)
                lineTo(737f, 223f)
                lineTo(510f, 310f)
                lineTo(462f, 262f)
                lineTo(840f, 120f)
                lineTo(698f, 498f)
                close()
                moveTo(545f, 726f)
                lineTo(603f, 575f)
                lineTo(385f, 357f)
                lineTo(235f, 415f)
                lineTo(459f, 501f)
                lineTo(545f, 726f)
                close()
                moveTo(580f, 380f)
                close()
                moveTo(494f, 466f)
                close()
            }
        }.build()
        return _NearMeDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _NearMeDisabled: ImageVector? = null

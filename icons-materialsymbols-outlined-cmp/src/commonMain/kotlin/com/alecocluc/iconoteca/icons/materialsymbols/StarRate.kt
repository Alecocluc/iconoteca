package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StarRate: ImageVector
    get() {
        if (_StarRate != null) {
            return _StarRate!!
        }
        _StarRate = ImageVector.Builder(
            name = "StarRate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(343f, 677f)
                lineTo(480f, 573f)
                lineTo(617f, 677f)
                lineTo(562f, 504f)
                lineTo(688f, 422f)
                lineTo(537f, 422f)
                lineTo(480f, 249f)
                lineTo(423f, 422f)
                lineTo(272f, 422f)
                lineTo(398f, 504f)
                lineTo(343f, 677f)
                close()
                moveTo(233f, 840f)
                lineTo(326f, 536f)
                lineTo(80f, 360f)
                lineTo(384f, 360f)
                lineTo(480f, 40f)
                lineTo(576f, 360f)
                lineTo(880f, 360f)
                lineTo(634f, 536f)
                lineTo(727f, 840f)
                lineTo(480f, 652f)
                lineTo(233f, 840f)
                close()
                moveTo(480f, 463f)
                close()
            }
        }.build()
        return _StarRate!!
    }

@Suppress("ObjectPropertyName")
private var _StarRate: ImageVector? = null

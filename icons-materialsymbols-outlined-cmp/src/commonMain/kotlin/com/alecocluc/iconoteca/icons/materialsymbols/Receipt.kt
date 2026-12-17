package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Receipt: ImageVector
    get() {
        if (_Receipt != null) {
            return _Receipt!!
        }
        _Receipt = ImageVector.Builder(
            name = "Receipt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 879f)
                lineTo(120f, 81f)
                lineTo(180f, 141f)
                lineTo(240f, 81f)
                lineTo(300f, 141f)
                lineTo(360f, 81f)
                lineTo(420f, 141f)
                lineTo(480f, 81f)
                lineTo(540f, 141f)
                lineTo(600f, 81f)
                lineTo(660f, 141f)
                lineTo(720f, 81f)
                lineTo(780f, 141f)
                lineTo(840f, 81f)
                lineTo(840f, 879f)
                lineTo(780f, 819f)
                lineTo(720f, 879f)
                lineTo(660f, 819f)
                lineTo(600f, 879f)
                lineTo(540f, 819f)
                lineTo(480f, 879f)
                lineTo(420f, 819.15f)
                lineTo(360f, 879f)
                lineTo(300f, 819.15f)
                lineTo(240f, 879f)
                lineTo(180f, 819.15f)
                lineTo(120f, 879f)
                close()
                moveTo(237f, 664f)
                lineTo(727f, 664f)
                lineTo(727f, 604f)
                lineTo(237f, 604f)
                lineTo(237f, 664f)
                close()
                moveTo(237f, 510f)
                lineTo(727f, 510f)
                lineTo(727f, 450f)
                lineTo(237f, 450f)
                lineTo(237f, 510f)
                close()
                moveTo(237f, 355f)
                lineTo(727f, 355f)
                lineTo(727f, 295f)
                lineTo(237f, 295f)
                lineTo(237f, 355f)
                close()
                moveTo(180f, 778f)
                lineTo(780f, 778f)
                lineTo(780f, 182f)
                lineTo(180f, 182f)
                lineTo(180f, 778f)
                close()
                moveTo(180f, 182f)
                lineTo(180f, 778f)
                lineTo(180f, 182f)
                close()
            }
        }.build()
        return _Receipt!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt: ImageVector? = null

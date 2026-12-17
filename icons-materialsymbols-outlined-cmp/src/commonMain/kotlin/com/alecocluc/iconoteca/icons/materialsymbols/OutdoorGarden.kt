package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.OutdoorGarden: ImageVector
    get() {
        if (_OutdoorGarden != null) {
            return _OutdoorGarden!!
        }
        _OutdoorGarden = ImageVector.Builder(
            name = "OutdoorGarden",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(240f, 120f)
                lineTo(360f, 210f)
                lineTo(480f, 120f)
                lineTo(600f, 210f)
                lineTo(720f, 120f)
                lineTo(880f, 240f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(327f, 780f)
                lineTo(327f, 263f)
                lineTo(240f, 195f)
                lineTo(140f, 270f)
                lineTo(140f, 780f)
                close()
                moveTo(387f, 780f)
                lineTo(573f, 780f)
                lineTo(573f, 263f)
                lineTo(480f, 195f)
                lineTo(387f, 263f)
                lineTo(387f, 780f)
                close()
                moveTo(633f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 270f)
                lineTo(720f, 195f)
                lineTo(633f, 263f)
                lineTo(633f, 780f)
                close()
            }
        }.build()
        return _OutdoorGarden!!
    }

@Suppress("ObjectPropertyName")
private var _OutdoorGarden: ImageVector? = null

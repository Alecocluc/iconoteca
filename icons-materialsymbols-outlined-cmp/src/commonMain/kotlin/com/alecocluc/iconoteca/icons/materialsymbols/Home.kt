package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Home: ImageVector
    get() {
        if (_Home != null) {
            return _Home!!
        }
        _Home = ImageVector.Builder(
            name = "Home",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 780f)
                lineTo(370f, 780f)
                lineTo(370f, 530f)
                lineTo(590f, 530f)
                lineTo(590f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 390f)
                lineTo(480f, 195f)
                lineTo(220f, 390f)
                lineTo(220f, 780f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(530f, 840f)
                lineTo(530f, 590f)
                lineTo(430f, 590f)
                lineTo(430f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(480f, 487f)
                close()
            }
        }.build()
        return _Home!!
    }

@Suppress("ObjectPropertyName")
private var _Home: ImageVector? = null

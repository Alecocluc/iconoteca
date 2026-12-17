package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Sdk: ImageVector
    get() {
        if (_Sdk != null) {
            return _Sdk!!
        }
        _Sdk = ImageVector.Builder(
            name = "Sdk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 245f)
                quadTo(120f, 235.2f, 123.5f, 226.45f)
                quadTo(127f, 217.7f, 134f, 210f)
                lineTo(191f, 136f)
                quadTo(197.46f, 128f, 205.71f, 124f)
                quadTo(213.96f, 120f, 224f, 120f)
                lineTo(737f, 120f)
                quadTo(747.04f, 120f, 755.29f, 124f)
                quadTo(763.54f, 128f, 770f, 136f)
                lineTo(827f, 210f)
                quadTo(832f, 218f, 836f, 226.65f)
                quadTo(840f, 235.31f, 840f, 245f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(198f, 225f)
                lineTo(763f, 225f)
                lineTo(726.59f, 180f)
                lineTo(234f, 180f)
                lineTo(198f, 225f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 285f)
                lineTo(180f, 285f)
                lineTo(180f, 780f)
                close()
                moveTo(590f, 663f)
                lineTo(720f, 533f)
                lineTo(590f, 403f)
                lineTo(550f, 443f)
                lineTo(640f, 533f)
                lineTo(550f, 623f)
                lineTo(590f, 663f)
                close()
                moveTo(370f, 667f)
                lineTo(410f, 627f)
                lineTo(320f, 537f)
                lineTo(410f, 447f)
                lineTo(370f, 407f)
                lineTo(240f, 537f)
                lineTo(370f, 667f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 285f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Sdk!!
    }

@Suppress("ObjectPropertyName")
private var _Sdk: ImageVector? = null

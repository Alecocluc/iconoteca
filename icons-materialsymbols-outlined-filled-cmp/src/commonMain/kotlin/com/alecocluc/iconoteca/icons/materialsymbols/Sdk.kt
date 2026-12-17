package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Sdk: ImageVector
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
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 245f)
                quadTo(120f, 235f, 123.5f, 226.5f)
                quadTo(127f, 218f, 134f, 210f)
                lineTo(191f, 136f)
                quadTo(197f, 128f, 205.5f, 124f)
                quadTo(214f, 120f, 224f, 120f)
                lineTo(737f, 120f)
                quadTo(747f, 120f, 755.5f, 124f)
                quadTo(764f, 128f, 770f, 136f)
                lineTo(827f, 210f)
                quadTo(832f, 218f, 836f, 226.5f)
                quadTo(840f, 235f, 840f, 245f)
                lineTo(840f, 780f)
                quadTo(840f, 805f, 822.5f, 822.5f)
                quadTo(805f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(198f, 225f)
                lineTo(762f, 225f)
                lineTo(726f, 180f)
                lineTo(234f, 180f)
                lineTo(198f, 225f)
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
            }
        }.build()
        return _Sdk!!
    }

@Suppress("ObjectPropertyName")
private var _Sdk: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Store: ImageVector
    get() {
        if (_Store != null) {
            return _Store!!
        }
        _Store = ImageVector.Builder(
            name = "Store",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 220f)
                lineTo(160f, 160f)
                lineTo(802f, 160f)
                lineTo(802f, 220f)
                lineTo(160f, 220f)
                close()
                moveTo(165f, 800f)
                lineTo(165f, 542f)
                lineTo(116f, 542f)
                lineTo(116f, 482f)
                lineTo(160f, 280f)
                lineTo(801f, 280f)
                lineTo(845f, 482f)
                lineTo(845f, 542f)
                lineTo(796f, 542f)
                lineTo(796f, 800f)
                lineTo(736f, 800f)
                lineTo(736f, 542f)
                lineTo(547f, 542f)
                lineTo(547f, 800f)
                lineTo(165f, 800f)
                close()
                moveTo(225f, 740f)
                lineTo(487f, 740f)
                lineTo(487f, 542f)
                lineTo(225f, 542f)
                lineTo(225f, 740f)
                close()
                moveTo(175f, 482f)
                lineTo(786f, 482f)
                lineTo(175f, 482f)
                close()
                moveTo(175f, 482f)
                lineTo(786f, 482f)
                lineTo(755f, 340f)
                lineTo(206f, 340f)
                lineTo(175f, 482f)
                close()
            }
        }.build()
        return _Store!!
    }

@Suppress("ObjectPropertyName")
private var _Store: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WbIridescent: ImageVector
    get() {
        if (_WbIridescent != null) {
            return _WbIridescent!!
        }
        _WbIridescent = ImageVector.Builder(
            name = "WbIridescent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 584f)
                lineTo(216f, 376f)
                lineTo(744f, 376f)
                lineTo(744f, 584f)
                lineTo(216f, 584f)
                close()
                moveTo(452f, 190f)
                lineTo(452f, 80f)
                lineTo(512f, 80f)
                lineTo(512f, 190f)
                lineTo(452f, 190f)
                close()
                moveTo(749f, 297f)
                lineTo(707f, 255f)
                lineTo(775f, 187f)
                lineTo(817f, 229f)
                lineTo(749f, 297f)
                close()
                moveTo(452f, 880f)
                lineTo(452f, 770f)
                lineTo(512f, 770f)
                lineTo(512f, 880f)
                lineTo(452f, 880f)
                close()
                moveTo(775f, 770f)
                lineTo(707f, 702f)
                lineTo(749f, 660f)
                lineTo(817f, 728f)
                lineTo(775f, 770f)
                close()
                moveTo(211f, 297f)
                lineTo(143f, 229f)
                lineTo(185f, 187f)
                lineTo(253f, 255f)
                lineTo(211f, 297f)
                close()
                moveTo(185f, 770f)
                lineTo(143f, 728f)
                lineTo(211f, 660f)
                lineTo(253f, 702f)
                lineTo(185f, 770f)
                close()
                moveTo(276f, 524f)
                lineTo(684f, 524f)
                lineTo(684f, 436f)
                lineTo(276f, 436f)
                lineTo(276f, 524f)
                close()
                moveTo(276f, 524f)
                lineTo(276f, 436f)
                lineTo(276f, 524f)
                close()
            }
        }.build()
        return _WbIridescent!!
    }

@Suppress("ObjectPropertyName")
private var _WbIridescent: ImageVector? = null

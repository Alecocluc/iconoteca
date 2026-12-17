package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DocsAddOn: ImageVector
    get() {
        if (_DocsAddOn != null) {
            return _DocsAddOn!!
        }
        _DocsAddOn = ImageVector.Builder(
            name = "DocsAddOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(650f, 829f)
                lineTo(650f, 709f)
                lineTo(530f, 709f)
                lineTo(530f, 649f)
                lineTo(650f, 649f)
                lineTo(650f, 529f)
                lineTo(710f, 529f)
                lineTo(710f, 649f)
                lineTo(830f, 649f)
                lineTo(830f, 709f)
                lineTo(710f, 709f)
                lineTo(710f, 829f)
                lineTo(650f, 829f)
                close()
                moveTo(160f, 720f)
                lineTo(160f, 660f)
                lineTo(451f, 660f)
                lineTo(451f, 689f)
                quadTo(451f, 701f, 454f, 720f)
                lineTo(160f, 720f)
                close()
                moveTo(160f, 554f)
                lineTo(160f, 494f)
                lineTo(543f, 494f)
                quadTo(525.75f, 506.29f, 511.88f, 521.64f)
                quadTo(498f, 537f, 487f, 554f)
                lineTo(160f, 554f)
                close()
                moveTo(160f, 387f)
                lineTo(160f, 327f)
                lineTo(760f, 327f)
                lineTo(760f, 387f)
                lineTo(160f, 387f)
                close()
                moveTo(160f, 220f)
                lineTo(160f, 160f)
                lineTo(760f, 160f)
                lineTo(760f, 220f)
                lineTo(160f, 220f)
                close()
            }
        }.build()
        return _DocsAddOn!!
    }

@Suppress("ObjectPropertyName")
private var _DocsAddOn: ImageVector? = null

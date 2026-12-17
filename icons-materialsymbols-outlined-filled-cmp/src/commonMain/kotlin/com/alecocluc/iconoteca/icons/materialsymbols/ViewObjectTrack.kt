package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewObjectTrack: ImageVector
    get() {
        if (_ViewObjectTrack != null) {
            return _ViewObjectTrack!!
        }
        _ViewObjectTrack = ImageVector.Builder(
            name = "ViewObjectTrack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(291f, 800f)
                quadTo(236f, 800f, 198f, 760.5f)
                quadTo(160f, 721f, 160f, 665f)
                quadTo(160f, 609f, 198f, 569.5f)
                quadTo(236f, 530f, 291f, 530f)
                lineTo(749f, 530f)
                quadTo(804f, 530f, 842f, 569.5f)
                quadTo(880f, 609f, 880f, 665f)
                quadTo(880f, 721f, 842f, 760.5f)
                quadTo(804f, 800f, 749f, 800f)
                lineTo(291f, 800f)
                close()
                moveTo(211f, 430f)
                quadTo(156f, 430f, 118f, 390.5f)
                quadTo(80f, 351f, 80f, 295f)
                quadTo(80f, 239f, 118f, 199.5f)
                quadTo(156f, 160f, 211f, 160f)
                lineTo(669f, 160f)
                quadTo(724f, 160f, 762f, 199.5f)
                quadTo(800f, 239f, 800f, 295f)
                quadTo(800f, 351f, 762f, 390.5f)
                quadTo(724f, 430f, 669f, 430f)
                lineTo(211f, 430f)
                close()
            }
        }.build()
        return _ViewObjectTrack!!
    }

@Suppress("ObjectPropertyName")
private var _ViewObjectTrack: ImageVector? = null

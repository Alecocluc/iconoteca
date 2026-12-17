package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stream: ImageVector
    get() {
        if (_Stream != null) {
            return _Stream!!
        }
        _Stream = ImageVector.Builder(
            name = "Stream",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(95f, 515f)
                quadTo(80f, 500f, 80f, 480f)
                quadTo(80f, 460f, 95f, 445f)
                quadTo(110f, 430f, 130f, 430f)
                quadTo(150f, 430f, 165f, 445f)
                quadTo(180f, 460f, 180f, 480f)
                quadTo(180f, 500f, 165f, 515f)
                quadTo(150f, 530f, 130f, 530f)
                quadTo(110f, 530f, 95f, 515f)
                close()
                moveTo(203f, 799f)
                lineTo(160f, 756f)
                lineTo(333f, 583f)
                lineTo(376f, 626f)
                lineTo(203f, 799f)
                close()
                moveTo(333f, 375f)
                lineTo(161f, 203f)
                lineTo(204f, 160f)
                lineTo(376f, 332f)
                lineTo(333f, 375f)
                close()
                moveTo(445f, 865f)
                quadTo(430f, 850f, 430f, 830f)
                quadTo(430f, 810f, 445f, 795f)
                quadTo(460f, 780f, 480f, 780f)
                quadTo(500f, 780f, 515f, 795f)
                quadTo(530f, 810f, 530f, 830f)
                quadTo(530f, 850f, 515f, 865f)
                quadTo(500f, 880f, 480f, 880f)
                quadTo(460f, 880f, 445f, 865f)
                close()
                moveTo(445f, 165f)
                quadTo(430f, 150f, 430f, 130f)
                quadTo(430f, 110f, 445f, 95f)
                quadTo(460f, 80f, 480f, 80f)
                quadTo(500f, 80f, 515f, 95f)
                quadTo(530f, 110f, 530f, 130f)
                quadTo(530f, 150f, 515f, 165f)
                quadTo(500f, 180f, 480f, 180f)
                quadTo(460f, 180f, 445f, 165f)
                close()
                moveTo(627f, 375f)
                lineTo(584f, 332f)
                lineTo(756f, 160f)
                lineTo(799f, 203f)
                lineTo(627f, 375f)
                close()
                moveTo(756f, 798f)
                lineTo(584f, 626f)
                lineTo(627f, 583f)
                lineTo(799f, 755f)
                lineTo(756f, 798f)
                close()
                moveTo(795f, 515f)
                quadTo(780f, 500f, 780f, 480f)
                quadTo(780f, 460f, 795f, 445f)
                quadTo(810f, 430f, 830f, 430f)
                quadTo(850f, 430f, 865f, 445f)
                quadTo(880f, 460f, 880f, 480f)
                quadTo(880f, 500f, 865f, 515f)
                quadTo(850f, 530f, 830f, 530f)
                quadTo(810f, 530f, 795f, 515f)
                close()
            }
        }.build()
        return _Stream!!
    }

@Suppress("ObjectPropertyName")
private var _Stream: ImageVector? = null

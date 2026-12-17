package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.GlobeAsia: ImageVector
    get() {
        if (_GlobeAsia != null) {
            return _GlobeAsia!!
        }
        _GlobeAsia = ImageVector.Builder(
            name = "GlobeAsia",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(442f, 816f)
                lineTo(448.28f, 638.81f)
                lineTo(576f, 513f)
                lineTo(659f, 513f)
                lineTo(659f, 591f)
                lineTo(754.46f, 605f)
                quadTo(766f, 576f, 772.5f, 544f)
                quadTo(779f, 512f, 779f, 479f)
                quadTo(779f, 385f, 732.5f, 308.5f)
                quadTo(686f, 232f, 610f, 187f)
                lineTo(610f, 310f)
                lineTo(484f, 310f)
                lineTo(484f, 436.5f)
                lineTo(400f, 436.5f)
                lineTo(400f, 563f)
                lineTo(314.44f, 563f)
                lineTo(231f, 437f)
                lineTo(189.2f, 437f)
                lineTo(189.2f, 479.02f)
                lineTo(115f, 562f)
                quadTo(143f, 671f, 233.75f, 743.5f)
                quadTo(324.5f, 816f, 442f, 816f)
                close()
                moveTo(610f, 563f)
                lineTo(484f, 563f)
                lineTo(484f, 479f)
                lineTo(610f, 479f)
                lineTo(610f, 563f)
                close()
                moveTo(610.35f, 310f)
                lineTo(696f, 310f)
                lineTo(653f, 437f)
                lineTo(567f, 437f)
                lineTo(610.35f, 310f)
                close()
                moveTo(442.27f, 880f)
                quadTo(359.53f, 880f, 286.77f, 848.5f)
                quadTo(214f, 817f, 159.5f, 762.5f)
                quadTo(105f, 708f, 73.5f, 635.16f)
                quadTo(42f, 562.32f, 42f, 479.5f)
                quadTo(42f, 396.68f, 73.5f, 323.84f)
                quadTo(105f, 251f, 159.5f, 197f)
                quadTo(214f, 143f, 286.84f, 111.5f)
                quadTo(359.68f, 80f, 442.5f, 80f)
                quadTo(525.32f, 80f, 598.16f, 111.5f)
                quadTo(671f, 143f, 725f, 197f)
                quadTo(779f, 251f, 810.5f, 324f)
                quadTo(842f, 397f, 842f, 479.73f)
                quadTo(842f, 562.47f, 810.5f, 635.23f)
                quadTo(779f, 708f, 725f, 762.32f)
                quadTo(671f, 816.63f, 598f, 848.32f)
                quadTo(525f, 880f, 442.27f, 880f)
                close()
            }
        }.build()
        return _GlobeAsia!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeAsia: ImageVector? = null

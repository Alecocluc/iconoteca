package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AppBadging: ImageVector
    get() {
        if (_AppBadging != null) {
            return _AppBadging!!
        }
        _AppBadging = ImageVector.Builder(
            name = "AppBadging",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(720f, 350f)
                quadTo(675f, 350f, 642.5f, 317.5f)
                quadTo(610f, 285f, 610f, 240f)
                quadTo(610f, 194f, 642.5f, 162f)
                quadTo(675f, 130f, 720f, 130f)
                quadTo(766f, 130f, 798f, 162f)
                quadTo(830f, 194f, 830f, 240f)
                quadTo(830f, 285f, 798f, 317.5f)
                quadTo(766f, 350f, 720f, 350f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325.5f, 111.5f)
                quadTo(399f, 80f, 482f, 80f)
                quadTo(532f, 80f, 559.5f, 87.5f)
                quadTo(587f, 95f, 591f, 109f)
                quadTo(593f, 116f, 591.5f, 123.5f)
                quadTo(590f, 131f, 585f, 138f)
                quadTo(568f, 161f, 559f, 186.5f)
                quadTo(550f, 212f, 550f, 240f)
                quadTo(550f, 310f, 600f, 360f)
                quadTo(650f, 410f, 720f, 410f)
                quadTo(746f, 410f, 772.5f, 401f)
                quadTo(799f, 392f, 822f, 375f)
                quadTo(828f, 370f, 835.5f, 368.5f)
                quadTo(843f, 367f, 851f, 369f)
                quadTo(865f, 373f, 872.5f, 400.5f)
                quadTo(880f, 428f, 880f, 478f)
                quadTo(880f, 561f, 848.5f, 634.5f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _AppBadging!!
    }

@Suppress("ObjectPropertyName")
private var _AppBadging: ImageVector? = null

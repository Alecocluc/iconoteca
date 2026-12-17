package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EditSquare: ImageVector
    get() {
        if (_EditSquare != null) {
            return _EditSquare!!
        }
        _EditSquare = ImageVector.Builder(
            name = "EditSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(513f, 120f)
                quadTo(528f, 120f, 535.5f, 129.32f)
                quadTo(543f, 138.64f, 543f, 149.82f)
                quadTo(543f, 161f, 535.32f, 170.5f)
                quadTo(527.63f, 180f, 513f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 444f)
                quadTo(780f, 429f, 789.32f, 421.5f)
                quadTo(798.64f, 414f, 809.82f, 414f)
                quadTo(821f, 414f, 830.5f, 421.5f)
                quadTo(840f, 429f, 840f, 444f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(360f, 570f)
                lineTo(360f, 455f)
                quadTo(360f, 442.56f, 365f, 431.28f)
                quadTo(370f, 420f, 378f, 412f)
                lineTo(742f, 48f)
                quadTo(751f, 39f, 762f, 35f)
                quadTo(773f, 31f, 784f, 31f)
                quadTo(795f, 31f, 806.32f, 35.5f)
                quadTo(817.63f, 40f, 827f, 49f)
                lineTo(910f, 133f)
                quadTo(918.61f, 141.96f, 923.3f, 152.78f)
                quadTo(928f, 163.61f, 928f, 174.8f)
                quadTo(928f, 186f, 923.5f, 197.5f)
                quadTo(919f, 209f, 910f, 218f)
                lineTo(548f, 582f)
                quadTo(540f, 590f, 528.72f, 595f)
                quadTo(517.44f, 600f, 505f, 600f)
                lineTo(390f, 600f)
                quadTo(377.25f, 600f, 368.63f, 591.37f)
                quadTo(360f, 582.75f, 360f, 570f)
                close()
                moveTo(868f, 175f)
                lineTo(784f, 91f)
                lineTo(868f, 175f)
                close()
                moveTo(420f, 540f)
                lineTo(505f, 540f)
                lineTo(758f, 287f)
                lineTo(715f, 245f)
                lineTo(672f, 203f)
                lineTo(420f, 454f)
                lineTo(420f, 540f)
                close()
                moveTo(715f, 245f)
                lineTo(672f, 203f)
                lineTo(715f, 245f)
                lineTo(758f, 287f)
                lineTo(715f, 245f)
                close()
            }
        }.build()
        return _EditSquare!!
    }

@Suppress("ObjectPropertyName")
private var _EditSquare: ImageVector? = null

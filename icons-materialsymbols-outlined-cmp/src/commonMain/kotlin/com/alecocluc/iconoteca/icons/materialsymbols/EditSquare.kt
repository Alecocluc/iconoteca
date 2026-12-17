package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EditSquare: ImageVector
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
                lineTo(585f, 120f)
                lineTo(525f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 432f)
                lineTo(840f, 372f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(360f, 600f)
                lineTo(360f, 430f)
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
                lineTo(530f, 600f)
                lineTo(360f, 600f)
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

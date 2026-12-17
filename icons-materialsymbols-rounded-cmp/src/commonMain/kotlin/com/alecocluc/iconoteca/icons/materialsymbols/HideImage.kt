package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HideImage: ImageVector
    get() {
        if (_HideImage != null) {
            return _HideImage!!
        }
        _HideImage = ImageVector.Builder(
            name = "HideImage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 180f)
                lineTo(840f, 665f)
                quadTo(840f, 680f, 830.68f, 687.5f)
                quadTo(821.36f, 695f, 810.18f, 695f)
                quadTo(799f, 695f, 789.5f, 687.32f)
                quadTo(780f, 679.63f, 780f, 665f)
                lineTo(780f, 180f)
                lineTo(294f, 180f)
                quadTo(279f, 180f, 271.5f, 170.68f)
                quadTo(264f, 161.36f, 264f, 150.18f)
                quadTo(264f, 139f, 271.5f, 129.5f)
                quadTo(279f, 120f, 294f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 218f)
                lineTo(78f, 176f)
                quadTo(69f, 167f, 69f, 154.5f)
                quadTo(69f, 142f, 78f, 133f)
                quadTo(87f, 124f, 99.5f, 124f)
                quadTo(112f, 124f, 121f, 133f)
                lineTo(828f, 840f)
                quadTo(837f, 849f, 837f, 861f)
                quadTo(837f, 873f, 828f, 882f)
                quadTo(819f, 891f, 806.5f, 891f)
                quadTo(794f, 891f, 785f, 882f)
                lineTo(742f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(586f, 683f)
                lineTo(266f, 683f)
                quadTo(257.5f, 683f, 253.25f, 675f)
                quadTo(249f, 667f, 255f, 659f)
                lineTo(341f, 547f)
                quadTo(346f, 541f, 353f, 541f)
                quadTo(360f, 541f, 365f, 547f)
                lineTo(446f, 658f)
                lineTo(496f, 593f)
                lineTo(180f, 277f)
                lineTo(180f, 780f)
                lineTo(683f, 780f)
                lineTo(586f, 683f)
                close()
                moveTo(537f, 423f)
                close()
                moveTo(432f, 528f)
                close()
            }
        }.build()
        return _HideImage!!
    }

@Suppress("ObjectPropertyName")
private var _HideImage: ImageVector? = null

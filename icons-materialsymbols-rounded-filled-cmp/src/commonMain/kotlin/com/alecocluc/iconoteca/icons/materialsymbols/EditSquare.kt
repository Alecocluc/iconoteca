package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EditSquare: ImageVector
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
                moveTo(390f, 600f)
                quadTo(377f, 600f, 368.5f, 591.5f)
                quadTo(360f, 583f, 360f, 570f)
                lineTo(360f, 455f)
                quadTo(360f, 443f, 365f, 431.5f)
                quadTo(370f, 420f, 378f, 412f)
                lineTo(742f, 48f)
                quadTo(751f, 39f, 762f, 35f)
                quadTo(773f, 31f, 784f, 31f)
                quadTo(795f, 31f, 806.5f, 35.5f)
                quadTo(818f, 40f, 827f, 49f)
                lineTo(910f, 133f)
                quadTo(919f, 142f, 923.5f, 153f)
                quadTo(928f, 164f, 928f, 175f)
                quadTo(928f, 186f, 923.5f, 197.5f)
                quadTo(919f, 209f, 910f, 218f)
                lineTo(548f, 582f)
                quadTo(540f, 590f, 528.5f, 595f)
                quadTo(517f, 600f, 505f, 600f)
                lineTo(390f, 600f)
                close()
                moveTo(800f, 245f)
                lineTo(868f, 175f)
                lineTo(784f, 91f)
                lineTo(715f, 160f)
                lineTo(800f, 245f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(513f, 120f)
                quadTo(523f, 120f, 530f, 125.5f)
                quadTo(537f, 131f, 540f, 139f)
                quadTo(543f, 147f, 542f, 155.5f)
                quadTo(541f, 164f, 534f, 171f)
                lineTo(318f, 387f)
                quadTo(310f, 395f, 305f, 406.5f)
                quadTo(300f, 418f, 300f, 430f)
                lineTo(300f, 600f)
                quadTo(300f, 625f, 317.5f, 642.5f)
                quadTo(335f, 660f, 360f, 660f)
                lineTo(527f, 660f)
                quadTo(539f, 660f, 550.5f, 655f)
                quadTo(562f, 650f, 570f, 642f)
                lineTo(789f, 423f)
                quadTo(796f, 416f, 804.5f, 415f)
                quadTo(813f, 414f, 821f, 417f)
                quadTo(829f, 420f, 834.5f, 427f)
                quadTo(840f, 434f, 840f, 444f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _EditSquare!!
    }

@Suppress("ObjectPropertyName")
private var _EditSquare: ImageVector? = null

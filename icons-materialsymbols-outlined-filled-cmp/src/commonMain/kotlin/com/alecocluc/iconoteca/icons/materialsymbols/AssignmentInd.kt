package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AssignmentInd: ImageVector
    get() {
        if (_AssignmentInd != null) {
            return _AssignmentInd!!
        }
        _AssignmentInd = ImageVector.Builder(
            name = "AssignmentInd",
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
                lineTo(387f, 120f)
                quadTo(385f, 83f, 413f, 53.5f)
                quadTo(441f, 24f, 480f, 24f)
                quadTo(519f, 24f, 547f, 53.5f)
                quadTo(575f, 83f, 573f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(501.5f, 129.5f)
                quadTo(510f, 121f, 510f, 108f)
                quadTo(510f, 95f, 501.5f, 86.5f)
                quadTo(493f, 78f, 480f, 78f)
                quadTo(467f, 78f, 458.5f, 86.5f)
                quadTo(450f, 95f, 450f, 108f)
                quadTo(450f, 121f, 458.5f, 129.5f)
                quadTo(467f, 138f, 480f, 138f)
                quadTo(493f, 138f, 501.5f, 129.5f)
                close()
                moveTo(580f, 519f)
                quadTo(620f, 479f, 620f, 421f)
                quadTo(620f, 363f, 580f, 323f)
                quadTo(540f, 283f, 482f, 283f)
                quadTo(424f, 283f, 384f, 323f)
                quadTo(344f, 363f, 344f, 421f)
                quadTo(344f, 479f, 384f, 519f)
                quadTo(424f, 559f, 482f, 559f)
                quadTo(540f, 559f, 580f, 519f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 743f)
                quadTo(720f, 687f, 644f, 652.5f)
                quadTo(568f, 618f, 480f, 618f)
                quadTo(392f, 618f, 316f, 652.5f)
                quadTo(240f, 687f, 180f, 743f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _AssignmentInd!!
    }

@Suppress("ObjectPropertyName")
private var _AssignmentInd: ImageVector? = null

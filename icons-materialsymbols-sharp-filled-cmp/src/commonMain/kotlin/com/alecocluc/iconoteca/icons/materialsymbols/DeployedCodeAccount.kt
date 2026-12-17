package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DeployedCodeAccount: ImageVector
    get() {
        if (_DeployedCodeAccount != null) {
            return _DeployedCodeAccount!!
        }
        _DeployedCodeAccount = ImageVector.Builder(
            name = "DeployedCodeAccount",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 850f)
                lineTo(500f, 745f)
                lineTo(500f, 536f)
                lineTo(680f, 431f)
                lineTo(860f, 536f)
                lineTo(860f, 745f)
                lineTo(680f, 850f)
                close()
                moveTo(80f, 796f)
                lineTo(80f, 702f)
                quadTo(80f, 667f, 97.5f, 639f)
                quadTo(115f, 611f, 148f, 596f)
                quadTo(220f, 564f, 281.5f, 550f)
                quadTo(343f, 536f, 400f, 536f)
                lineTo(423f, 536f)
                quadTo(402f, 587f, 404f, 670.5f)
                quadTo(406f, 754f, 438f, 796f)
                lineTo(80f, 796f)
                close()
                moveTo(292f, 433f)
                quadTo(250f, 391f, 250f, 325f)
                quadTo(250f, 259f, 292f, 217f)
                quadTo(334f, 175f, 400f, 175f)
                quadTo(466f, 175f, 508f, 217f)
                quadTo(550f, 259f, 550f, 325f)
                quadTo(550f, 391f, 508f, 433f)
                quadTo(466f, 475f, 400f, 475f)
                quadTo(334f, 475f, 292f, 433f)
                close()
                moveTo(578f, 548f)
                lineTo(680f, 608f)
                lineTo(782f, 548f)
                lineTo(680f, 489f)
                lineTo(578f, 548f)
                close()
                moveTo(705f, 776f)
                lineTo(810f, 716f)
                lineTo(810f, 590f)
                lineTo(705f, 652f)
                lineTo(705f, 776f)
                close()
                moveTo(550f, 716f)
                lineTo(655f, 778f)
                lineTo(655f, 653f)
                lineTo(550f, 592f)
                lineTo(550f, 716f)
                close()
            }
        }.build()
        return _DeployedCodeAccount!!
    }

@Suppress("ObjectPropertyName")
private var _DeployedCodeAccount: ImageVector? = null

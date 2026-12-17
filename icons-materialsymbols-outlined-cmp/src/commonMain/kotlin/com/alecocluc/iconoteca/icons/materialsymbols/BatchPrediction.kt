package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BatchPrediction: ImageVector
    get() {
        if (_BatchPrediction != null) {
            return _BatchPrediction!!
        }
        _BatchPrediction = ImageVector.Builder(
            name = "BatchPrediction",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 880f)
                quadTo(236f, 880f, 218f, 862f)
                quadTo(200f, 844f, 200f, 820f)
                lineTo(200f, 387f)
                quadTo(200f, 363f, 218f, 345f)
                quadTo(236f, 327f, 260f, 327f)
                lineTo(700f, 327f)
                quadTo(724f, 327f, 742f, 345f)
                quadTo(760f, 363f, 760f, 387f)
                lineTo(760f, 820f)
                quadTo(760f, 844f, 742f, 862f)
                quadTo(724f, 880f, 700f, 880f)
                lineTo(260f, 880f)
                close()
                moveTo(260f, 820f)
                lineTo(700f, 820f)
                lineTo(700f, 387f)
                lineTo(260f, 387f)
                lineTo(260f, 820f)
                close()
                moveTo(450f, 768f)
                lineTo(510f, 768f)
                lineTo(510f, 727f)
                lineTo(450f, 727f)
                lineTo(450f, 768f)
                close()
                moveTo(450f, 686f)
                lineTo(510f, 686f)
                quadTo(510f, 665f, 520.45f, 647.14f)
                quadTo(530.9f, 629.28f, 543f, 612f)
                quadTo(554f, 595f, 563.5f, 577.5f)
                quadTo(573f, 560f, 573f, 540.35f)
                quadTo(573f, 502f, 545.5f, 476f)
                quadTo(518f, 450f, 480f, 450f)
                quadTo(442f, 450f, 415f, 476.17f)
                quadTo(388f, 502.35f, 388f, 540f)
                quadTo(388f, 559.58f, 397f, 577.29f)
                quadTo(406f, 595f, 417f, 612f)
                quadTo(428f, 629f, 439f, 647f)
                quadTo(450f, 665f, 450f, 686f)
                close()
                moveTo(242f, 254f)
                quadTo(242f, 233f, 256.88f, 218f)
                quadTo(271.75f, 203f, 293f, 203f)
                lineTo(668f, 203f)
                quadTo(688.83f, 203f, 703.42f, 217.87f)
                quadTo(718f, 232.75f, 718f, 254f)
                lineTo(242f, 254f)
                close()
                moveTo(284f, 131f)
                quadTo(284f, 110f, 298.58f, 95f)
                quadTo(313.17f, 80f, 334f, 80f)
                lineTo(626f, 80f)
                quadTo(647.25f, 80f, 662.13f, 94.87f)
                quadTo(677f, 109.75f, 677f, 131f)
                lineTo(284f, 131f)
                close()
                moveTo(480f, 603f)
                close()
            }
        }.build()
        return _BatchPrediction!!
    }

@Suppress("ObjectPropertyName")
private var _BatchPrediction: ImageVector? = null

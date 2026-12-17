package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ConnectedTv: ImageVector
    get() {
        if (_ConnectedTv != null) {
            return _ConnectedTv!!
        }
        _ConnectedTv = ImageVector.Builder(
            name = "ConnectedTv",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 640f)
                lineTo(270f, 640f)
                quadTo(266f, 612f, 247f, 592f)
                quadTo(228f, 572f, 200f, 570f)
                lineTo(200f, 640f)
                close()
                moveTo(322f, 640f)
                lineTo(370f, 640f)
                quadTo(370f, 569f, 320.27f, 519.5f)
                quadTo(270.55f, 470f, 200f, 470f)
                lineTo(200f, 518f)
                quadTo(251f, 518f, 286.5f, 553.65f)
                quadTo(322f, 589.31f, 322f, 640f)
                close()
                moveTo(422f, 640f)
                lineTo(470f, 640f)
                quadTo(470f, 584.31f, 448.91f, 534.95f)
                quadTo(427.81f, 485.59f, 391.11f, 448.89f)
                quadTo(354.41f, 412.19f, 305.05f, 391.09f)
                quadTo(255.69f, 370f, 200f, 370f)
                lineTo(200f, 418f)
                quadTo(293f, 418f, 357.5f, 482.5f)
                quadTo(422f, 547f, 422f, 640f)
                close()
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _ConnectedTv!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectedTv: ImageVector? = null

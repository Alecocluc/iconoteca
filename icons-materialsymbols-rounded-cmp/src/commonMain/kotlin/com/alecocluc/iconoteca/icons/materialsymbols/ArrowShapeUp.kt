package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ArrowShapeUp: ImageVector
    get() {
        if (_ArrowShapeUp != null) {
            return _ArrowShapeUp!!
        }
        _ArrowShapeUp = ImageVector.Builder(
            name = "ArrowShapeUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 810f)
                lineTo(320f, 610f)
                lineTo(167f, 610f)
                quadTo(153f, 610f, 146.5f, 597f)
                quadTo(140f, 584f, 149f, 573f)
                lineTo(457f, 189f)
                quadTo(465.88f, 178f, 479.94f, 178f)
                quadTo(494f, 178f, 503f, 189f)
                lineTo(811f, 573f)
                quadTo(820f, 584f, 813.5f, 597f)
                quadTo(807f, 610f, 793f, 610f)
                lineTo(640f, 610f)
                lineTo(640f, 810f)
                quadTo(640f, 822.75f, 631.38f, 831.37f)
                quadTo(622.75f, 840f, 610f, 840f)
                lineTo(350f, 840f)
                quadTo(337.25f, 840f, 328.63f, 831.37f)
                quadTo(320f, 822.75f, 320f, 810f)
                close()
                moveTo(380f, 780f)
                lineTo(580f, 780f)
                lineTo(580f, 580f)
                quadTo(580f, 567f, 588.63f, 558.5f)
                quadTo(597.25f, 550f, 610f, 550f)
                lineTo(713f, 550f)
                lineTo(480f, 257f)
                lineTo(247f, 550f)
                lineTo(350f, 550f)
                quadTo(362.75f, 550f, 371.38f, 558.62f)
                quadTo(380f, 567.25f, 380f, 580f)
                lineTo(380f, 780f)
                close()
                moveTo(480f, 550f)
                close()
            }
        }.build()
        return _ArrowShapeUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShapeUp: ImageVector? = null

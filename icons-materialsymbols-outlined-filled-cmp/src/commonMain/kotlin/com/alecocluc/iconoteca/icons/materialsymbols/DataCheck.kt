package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DataCheck: ImageVector
    get() {
        if (_DataCheck != null) {
            return _DataCheck!!
        }
        _DataCheck = ImageVector.Builder(
            name = "DataCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(612f, 410f)
                lineTo(753f, 268f)
                lineTo(725f, 240f)
                lineTo(612f, 353f)
                lineTo(555f, 296f)
                lineTo(527f, 325f)
                lineTo(612f, 410f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 740f)
                lineTo(600f, 740f)
                lineTo(600f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(505.5f, 454.39f)
                quadTo(450f, 398.79f, 450f, 319.89f)
                quadTo(450f, 241f, 505.61f, 185.5f)
                quadTo(561.21f, 130f, 640.11f, 130f)
                quadTo(719f, 130f, 774.5f, 185.61f)
                quadTo(830f, 241.21f, 830f, 320.11f)
                quadTo(830f, 399f, 774.39f, 454.5f)
                quadTo(718.79f, 510f, 639.89f, 510f)
                quadTo(561f, 510f, 505.5f, 454.39f)
                close()
                moveTo(120f, 460f)
                lineTo(120f, 400f)
                lineTo(382f, 400f)
                quadTo(387.32f, 416.32f, 394.16f, 431.16f)
                quadTo(401f, 446f, 409f, 460f)
                lineTo(120f, 460f)
                close()
                moveTo(120f, 630f)
                lineTo(120f, 570f)
                lineTo(539f, 570f)
                quadTo(552.8f, 576.36f, 568.4f, 580.68f)
                quadTo(584f, 585f, 600f, 587f)
                lineTo(600f, 630f)
                lineTo(120f, 630f)
                close()
            }
        }.build()
        return _DataCheck!!
    }

@Suppress("ObjectPropertyName")
private var _DataCheck: ImageVector? = null

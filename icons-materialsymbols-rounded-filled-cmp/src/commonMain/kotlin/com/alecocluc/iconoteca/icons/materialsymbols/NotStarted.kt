package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NotStarted: ImageVector
    get() {
        if (_NotStarted != null) {
            return _NotStarted!!
        }
        _NotStarted = ImageVector.Builder(
            name = "NotStarted",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(381.5f, 621.5f)
                quadTo(390f, 613f, 390f, 600f)
                lineTo(390f, 360f)
                quadTo(390f, 347f, 381.5f, 338.5f)
                quadTo(373f, 330f, 360f, 330f)
                quadTo(347f, 330f, 338.5f, 338.5f)
                quadTo(330f, 347f, 330f, 360f)
                lineTo(330f, 600f)
                quadTo(330f, 613f, 338.5f, 621.5f)
                quadTo(347f, 630f, 360f, 630f)
                quadTo(373f, 630f, 381.5f, 621.5f)
                close()
                moveTo(525f, 598f)
                lineTo(674f, 499f)
                quadTo(684f, 492f, 684f, 480f)
                quadTo(684f, 468f, 674f, 461f)
                lineTo(525f, 362f)
                quadTo(514f, 354f, 502f, 360.5f)
                quadTo(490f, 367f, 490f, 381f)
                lineTo(490f, 579f)
                quadTo(490f, 593f, 502f, 599.5f)
                quadTo(514f, 606f, 525f, 598f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _NotStarted!!
    }

@Suppress("ObjectPropertyName")
private var _NotStarted: ImageVector? = null

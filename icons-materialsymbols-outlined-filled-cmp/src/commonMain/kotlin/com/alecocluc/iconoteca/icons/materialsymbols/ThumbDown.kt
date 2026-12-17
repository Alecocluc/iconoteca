package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ThumbDown: ImageVector
    get() {
        if (_ThumbDown != null) {
            return _ThumbDown!!
        }
        _ThumbDown = ImageVector.Builder(
            name = "ThumbDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239f, 120f)
                lineTo(706f, 120f)
                lineTo(706f, 632f)
                lineTo(428f, 920f)
                lineTo(395f, 894f)
                quadTo(384f, 886f, 380.5f, 876f)
                quadTo(377f, 866f, 377f, 853f)
                lineTo(377f, 843f)
                lineTo(422f, 632f)
                lineTo(100f, 632f)
                quadTo(77f, 632f, 58.5f, 613.5f)
                quadTo(40f, 595f, 40f, 572f)
                lineTo(40f, 490f)
                quadTo(40f, 479f, 42.5f, 464.5f)
                quadTo(45f, 450f, 50f, 439f)
                lineTo(166f, 171f)
                quadTo(175f, 150f, 195.5f, 135f)
                quadTo(216f, 120f, 239f, 120f)
                close()
                moveTo(766f, 632f)
                lineTo(766f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 632f)
                lineTo(766f, 632f)
                close()
            }
        }.build()
        return _ThumbDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDown: ImageVector? = null

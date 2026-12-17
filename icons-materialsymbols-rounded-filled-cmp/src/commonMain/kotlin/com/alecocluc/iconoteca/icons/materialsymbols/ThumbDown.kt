package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ThumbDown: ImageVector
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
                moveTo(100f, 632f)
                quadTo(77f, 632f, 58.5f, 613.5f)
                quadTo(40f, 595f, 40f, 572f)
                lineTo(40f, 490f)
                quadTo(40f, 479f, 42.5f, 464.5f)
                quadTo(45f, 450f, 50f, 439f)
                lineTo(166f, 171f)
                quadTo(175f, 150f, 195.5f, 135f)
                quadTo(216f, 120f, 239f, 120f)
                lineTo(646f, 120f)
                quadTo(671f, 120f, 688.5f, 137.5f)
                quadTo(706f, 155f, 706f, 180f)
                lineTo(706f, 608f)
                quadTo(706f, 619f, 701.5f, 630f)
                quadTo(697f, 641f, 689f, 649f)
                lineTo(482f, 867f)
                quadTo(468f, 881f, 448.5f, 884f)
                quadTo(429f, 887f, 412f, 877f)
                quadTo(395f, 867f, 386.5f, 849f)
                quadTo(378f, 831f, 382f, 812f)
                lineTo(420f, 632f)
                lineTo(100f, 632f)
                close()
                moveTo(823f, 120f)
                quadTo(846f, 120f, 863f, 137f)
                quadTo(880f, 154f, 880f, 177f)
                lineTo(880f, 575f)
                quadTo(880f, 598f, 863f, 615f)
                quadTo(846f, 632f, 823f, 632f)
                quadTo(800f, 632f, 783f, 615f)
                quadTo(766f, 598f, 766f, 575f)
                lineTo(766f, 177f)
                quadTo(766f, 154f, 783f, 137f)
                quadTo(800f, 120f, 823f, 120f)
                close()
            }
        }.build()
        return _ThumbDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDown: ImageVector? = null

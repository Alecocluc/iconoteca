package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CloudLock: ImageVector
    get() {
        if (_CloudLock != null) {
            return _CloudLock!!
        }
        _CloudLock = ImageVector.Builder(
            name = "CloudLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 800f)
                quadTo(164f, 800f, 102f, 738f)
                quadTo(40f, 676f, 40f, 590f)
                quadTo(40f, 512f, 89.5f, 452.5f)
                quadTo(139f, 393f, 217f, 381f)
                quadTo(237f, 284f, 311f, 222.5f)
                quadTo(385f, 161f, 482f, 161f)
                quadTo(588f, 161f, 662.5f, 233.5f)
                quadTo(737f, 306f, 747f, 410f)
                quadTo(748f, 419f, 742f, 425.5f)
                quadTo(736f, 432f, 727f, 434f)
                quadTo(667f, 447f, 628.5f, 495f)
                quadTo(590f, 543f, 590f, 605f)
                lineTo(590f, 770f)
                quadTo(590f, 783f, 581.5f, 791.5f)
                quadTo(573f, 800f, 560f, 800f)
                lineTo(250f, 800f)
                close()
                moveTo(685f, 800f)
                quadTo(671f, 800f, 660.5f, 789.5f)
                quadTo(650f, 779f, 650f, 765f)
                lineTo(650f, 645f)
                quadTo(650f, 631f, 661.5f, 620.5f)
                quadTo(673f, 610f, 690f, 610f)
                lineTo(690f, 565f)
                quadTo(690f, 534f, 712f, 512f)
                quadTo(734f, 490f, 765f, 490f)
                quadTo(796f, 490f, 818f, 512f)
                quadTo(840f, 534f, 840f, 565f)
                lineTo(840f, 610f)
                quadTo(857f, 610f, 868.5f, 620.5f)
                quadTo(880f, 631f, 880f, 645f)
                lineTo(880f, 765f)
                quadTo(880f, 779f, 869.5f, 789.5f)
                quadTo(859f, 800f, 845f, 800f)
                lineTo(685f, 800f)
                close()
                moveTo(720f, 610f)
                lineTo(810f, 610f)
                lineTo(810f, 565f)
                quadTo(810f, 546f, 797f, 533f)
                quadTo(784f, 520f, 765f, 520f)
                quadTo(746f, 520f, 733f, 533f)
                quadTo(720f, 546f, 720f, 565f)
                lineTo(720f, 610f)
                close()
            }
        }.build()
        return _CloudLock!!
    }

@Suppress("ObjectPropertyName")
private var _CloudLock: ImageVector? = null

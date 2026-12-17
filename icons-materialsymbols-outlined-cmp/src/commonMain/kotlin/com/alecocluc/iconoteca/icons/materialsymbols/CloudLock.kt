package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CloudLock: ImageVector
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
                moveTo(478f, 589f)
                close()
                moveTo(590f, 800f)
                lineTo(250f, 800f)
                quadTo(164f, 800f, 102f, 738f)
                quadTo(40f, 676f, 40f, 590f)
                quadTo(40f, 512f, 89.5f, 452.5f)
                quadTo(139f, 393f, 217f, 381f)
                quadTo(237f, 284f, 311f, 222.5f)
                quadTo(385f, 161f, 482f, 161f)
                quadTo(594f, 161f, 669.5f, 240f)
                quadTo(745f, 319f, 748f, 431f)
                quadTo(732f, 433f, 716.95f, 436.97f)
                quadTo(701.89f, 440.94f, 688f, 448f)
                lineTo(688f, 438f)
                quadTo(688f, 349f, 627.5f, 285f)
                quadTo(567f, 221f, 478f, 221f)
                quadTo(389f, 221f, 328f, 285f)
                quadTo(267f, 349f, 267f, 438f)
                lineTo(248f, 438f)
                quadTo(186f, 438f, 143f, 481.5f)
                quadTo(100f, 525f, 100f, 589f)
                quadTo(100f, 651f, 143.93f, 695.5f)
                quadTo(187.86f, 740f, 250f, 740f)
                lineTo(590f, 740f)
                lineTo(590f, 800f)
                close()
                moveTo(685f, 800f)
                quadTo(671f, 800f, 660.5f, 789.5f)
                quadTo(650f, 779f, 650f, 765f)
                lineTo(650f, 645f)
                quadTo(650f, 631f, 661.5f, 620.5f)
                quadTo(673f, 610f, 690f, 610f)
                lineTo(690f, 565f)
                quadTo(690f, 534.06f, 712.04f, 512.03f)
                quadTo(734.09f, 490f, 765.04f, 490f)
                quadTo(796f, 490f, 818f, 512.03f)
                quadTo(840f, 534.06f, 840f, 565f)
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
                lineTo(810f, 565.09f)
                quadTo(810f, 546f, 797.09f, 533f)
                quadTo(784.18f, 520f, 765.09f, 520f)
                quadTo(746f, 520f, 733f, 532.94f)
                quadTo(720f, 545.87f, 720f, 565f)
                lineTo(720f, 610f)
                close()
            }
        }.build()
        return _CloudLock!!
    }

@Suppress("ObjectPropertyName")
private var _CloudLock: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextRotationAngledown: ImageVector
    get() {
        if (_TextRotationAngledown != null) {
            return _TextRotationAngledown!!
        }
        _TextRotationAngledown = ImageVector.Builder(
            name = "TextRotationAngledown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(498f, 780f)
                lineTo(113f, 395f)
                quadTo(104f, 386f, 104f, 374f)
                quadTo(104f, 362f, 113f, 353f)
                quadTo(122f, 344f, 134f, 344f)
                quadTo(146f, 344f, 155f, 353f)
                lineTo(540f, 738f)
                lineTo(540f, 690f)
                quadTo(540f, 677f, 548.5f, 668.5f)
                quadTo(557f, 660f, 570f, 660f)
                quadTo(583f, 660f, 591.5f, 668.5f)
                quadTo(600f, 677f, 600f, 690f)
                lineTo(600f, 810f)
                quadTo(600f, 823f, 591.5f, 831.5f)
                quadTo(583f, 840f, 570f, 840f)
                lineTo(450f, 840f)
                quadTo(437f, 840f, 428.5f, 831.5f)
                quadTo(420f, 823f, 420f, 810f)
                quadTo(420f, 797f, 428.5f, 788.5f)
                quadTo(437f, 780f, 450f, 780f)
                lineTo(498f, 780f)
                close()
                moveTo(486f, 313f)
                lineTo(387f, 360f)
                quadTo(379f, 364f, 371.5f, 362f)
                quadTo(364f, 360f, 358f, 355f)
                quadTo(348f, 345f, 350.5f, 331.5f)
                quadTo(353f, 318f, 366f, 312f)
                lineTo(743f, 142f)
                quadTo(751f, 138f, 759f, 139.5f)
                quadTo(767f, 141f, 773f, 147f)
                lineTo(787f, 161f)
                quadTo(793f, 167f, 794.5f, 175f)
                quadTo(796f, 183f, 792f, 191f)
                lineTo(621f, 569f)
                quadTo(616f, 581f, 602.5f, 583.5f)
                quadTo(589f, 586f, 579f, 576f)
                quadTo(573f, 570f, 571.5f, 562.5f)
                quadTo(570f, 555f, 574f, 547f)
                lineTo(620f, 449f)
                lineTo(486f, 313f)
                close()
                moveTo(530f, 291f)
                lineTo(642f, 405f)
                lineTo(741f, 195f)
                lineTo(739f, 192f)
                lineTo(530f, 291f)
                close()
            }
        }.build()
        return _TextRotationAngledown!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationAngledown: ImageVector? = null

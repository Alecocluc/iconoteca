package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FlashlightOff: ImageVector
    get() {
        if (_FlashlightOff != null) {
            return _FlashlightOff!!
        }
        _FlashlightOff = ImageVector.Builder(
            name = "FlashlightOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(784f, 851f)
                lineTo(630f, 697f)
                lineTo(630f, 820f)
                quadTo(630f, 844.75f, 612.38f, 862.37f)
                quadTo(594.75f, 880f, 570f, 880f)
                lineTo(390f, 880f)
                quadTo(365.25f, 880f, 347.63f, 862.37f)
                quadTo(330f, 844.75f, 330f, 820f)
                lineTo(330f, 397f)
                lineTo(77f, 144f)
                quadTo(68f, 135f, 68f, 123f)
                quadTo(68f, 111f, 77f, 102f)
                quadTo(86f, 93f, 98.5f, 93f)
                quadTo(111f, 93f, 120f, 102f)
                lineTo(827f, 809f)
                quadTo(836f, 818f, 836f, 830f)
                quadTo(836f, 842f, 827f, 851f)
                quadTo(818f, 860f, 805.5f, 860f)
                quadTo(793f, 860f, 784f, 851f)
                close()
                moveTo(390f, 820f)
                lineTo(570f, 820f)
                lineTo(570f, 637f)
                lineTo(390f, 457f)
                lineTo(390f, 820f)
                close()
                moveTo(720f, 140f)
                lineTo(720f, 286f)
                quadTo(720f, 295.27f, 717.69f, 303.77f)
                quadTo(715.38f, 312.27f, 710f, 320f)
                lineTo(622f, 448f)
                quadTo(614f, 460f, 602.73f, 461f)
                quadTo(591.45f, 462f, 582f, 456f)
                quadTo(577.6f, 453f, 574.3f, 448.5f)
                quadTo(571f, 444f, 570f, 439f)
                quadTo(569f, 434f, 570.13f, 428f)
                quadTo(571.25f, 422f, 575f, 416f)
                lineTo(660f, 291f)
                lineTo(660f, 256f)
                lineTo(372f, 256f)
                quadTo(358.92f, 256f, 350.46f, 247.32f)
                quadTo(342f, 238.65f, 342f, 225.82f)
                quadTo(342f, 213f, 350.63f, 204.5f)
                quadTo(359.25f, 196f, 372f, 196f)
                lineTo(660f, 196f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                quadTo(286.92f, 140f, 278.46f, 131.32f)
                quadTo(270f, 122.65f, 270f, 109.82f)
                quadTo(270f, 97f, 278.63f, 88.5f)
                quadTo(287.25f, 80f, 300f, 80f)
                lineTo(660f, 80f)
                quadTo(684.75f, 80f, 702.38f, 97.62f)
                quadTo(720f, 115.25f, 720f, 140f)
                close()
                moveTo(480f, 547f)
                close()
                moveTo(372f, 256f)
                close()
            }
        }.build()
        return _FlashlightOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PipExit: ImageVector
    get() {
        if (_PipExit != null) {
            return _PipExit!!
        }
        _PipExit = ImageVector.Builder(
            name = "PipExit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 470f)
                quadTo(80f, 457.25f, 88.68f, 448.62f)
                quadTo(97.35f, 440f, 110.18f, 440f)
                quadTo(123f, 440f, 131.5f, 448.62f)
                quadTo(140f, 457.25f, 140f, 470f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(470f, 220f)
                quadTo(457.25f, 220f, 448.63f, 211.32f)
                quadTo(440f, 202.65f, 440f, 189.82f)
                quadTo(440f, 177f, 448.63f, 168.5f)
                quadTo(457.25f, 160f, 470f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(547f, 510f)
                lineTo(676f, 639f)
                quadTo(685f, 648f, 697f, 648f)
                quadTo(709f, 648f, 718f, 638.95f)
                quadTo(727f, 629.89f, 727f, 617.45f)
                quadTo(727f, 605f, 718f, 596f)
                lineTo(589f, 467f)
                lineTo(677f, 467f)
                quadTo(689.75f, 467f, 698.38f, 458.32f)
                quadTo(707f, 449.65f, 707f, 436.82f)
                quadTo(707f, 424f, 698.38f, 415.5f)
                quadTo(689.75f, 407f, 677f, 407f)
                lineTo(517f, 407f)
                quadTo(504.25f, 407f, 495.63f, 415.62f)
                quadTo(487f, 424.25f, 487f, 437f)
                lineTo(487f, 597f)
                quadTo(487f, 609.75f, 495.68f, 618.37f)
                quadTo(504.35f, 627f, 517.18f, 627f)
                quadTo(530f, 627f, 538.5f, 618.37f)
                quadTo(547f, 609.75f, 547f, 597f)
                lineTo(547f, 510f)
                close()
                moveTo(110f, 380f)
                quadTo(97.25f, 380f, 88.63f, 371.37f)
                quadTo(80f, 362.75f, 80f, 350f)
                lineTo(80f, 190f)
                quadTo(80f, 177.25f, 88.63f, 168.62f)
                quadTo(97.25f, 160f, 110f, 160f)
                lineTo(350f, 160f)
                quadTo(362.75f, 160f, 371.38f, 168.62f)
                quadTo(380f, 177.25f, 380f, 190f)
                lineTo(380f, 350f)
                quadTo(380f, 362.75f, 371.38f, 371.37f)
                quadTo(362.75f, 380f, 350f, 380f)
                lineTo(110f, 380f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _PipExit!!
    }

@Suppress("ObjectPropertyName")
private var _PipExit: ImageVector? = null

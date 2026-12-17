package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PipExit: ImageVector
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
                quadTo(80f, 457f, 88.5f, 448.5f)
                quadTo(97f, 440f, 110f, 440f)
                lineTo(380f, 440f)
                quadTo(405f, 440f, 422.5f, 422.5f)
                quadTo(440f, 405f, 440f, 380f)
                lineTo(440f, 190f)
                quadTo(440f, 177f, 448.5f, 168.5f)
                quadTo(457f, 160f, 470f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(517f, 407f)
                quadTo(504f, 407f, 495.5f, 415.5f)
                quadTo(487f, 424f, 487f, 437f)
                lineTo(487f, 597f)
                quadTo(487f, 610f, 495.5f, 618.5f)
                quadTo(504f, 627f, 517f, 627f)
                quadTo(530f, 627f, 538.5f, 618.5f)
                quadTo(547f, 610f, 547f, 597f)
                lineTo(547f, 510f)
                lineTo(676f, 639f)
                quadTo(685f, 648f, 697f, 648f)
                quadTo(709f, 648f, 718f, 639f)
                quadTo(727f, 630f, 727f, 617.5f)
                quadTo(727f, 605f, 718f, 596f)
                lineTo(589f, 467f)
                lineTo(677f, 467f)
                quadTo(690f, 467f, 698.5f, 458.5f)
                quadTo(707f, 450f, 707f, 437f)
                quadTo(707f, 424f, 698.5f, 415.5f)
                quadTo(690f, 407f, 677f, 407f)
                lineTo(517f, 407f)
                close()
                moveTo(110f, 380f)
                quadTo(97f, 380f, 88.5f, 371.5f)
                quadTo(80f, 363f, 80f, 350f)
                lineTo(80f, 190f)
                quadTo(80f, 177f, 88.5f, 168.5f)
                quadTo(97f, 160f, 110f, 160f)
                lineTo(350f, 160f)
                quadTo(363f, 160f, 371.5f, 168.5f)
                quadTo(380f, 177f, 380f, 190f)
                lineTo(380f, 350f)
                quadTo(380f, 363f, 371.5f, 371.5f)
                quadTo(363f, 380f, 350f, 380f)
                lineTo(110f, 380f)
                close()
            }
        }.build()
        return _PipExit!!
    }

@Suppress("ObjectPropertyName")
private var _PipExit: ImageVector? = null

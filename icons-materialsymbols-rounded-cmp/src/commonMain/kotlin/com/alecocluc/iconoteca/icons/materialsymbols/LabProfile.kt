package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LabProfile: ImageVector
    get() {
        if (_LabProfile != null) {
            return _LabProfile!!
        }
        _LabProfile = ImageVector.Builder(
            name = "LabProfile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 470f)
                quadTo(337.25f, 470f, 328.63f, 461.32f)
                quadTo(320f, 452.65f, 320f, 439.82f)
                quadTo(320f, 427f, 328.63f, 418.5f)
                quadTo(337.25f, 410f, 350f, 410f)
                lineTo(610f, 410f)
                quadTo(622.75f, 410f, 631.38f, 418.68f)
                quadTo(640f, 427.35f, 640f, 440.18f)
                quadTo(640f, 453f, 631.38f, 461.5f)
                quadTo(622.75f, 470f, 610f, 470f)
                lineTo(350f, 470f)
                close()
                moveTo(350f, 310f)
                quadTo(337.25f, 310f, 328.63f, 301.32f)
                quadTo(320f, 292.65f, 320f, 279.82f)
                quadTo(320f, 267f, 328.63f, 258.5f)
                quadTo(337.25f, 250f, 350f, 250f)
                lineTo(610f, 250f)
                quadTo(622.75f, 250f, 631.38f, 258.68f)
                quadTo(640f, 267.35f, 640f, 280.18f)
                quadTo(640f, 293f, 631.38f, 301.5f)
                quadTo(622.75f, 310f, 610f, 310f)
                lineTo(350f, 310f)
                close()
                moveTo(220f, 570f)
                lineTo(540f, 570f)
                quadTo(566.43f, 570f, 589.22f, 582f)
                quadTo(612f, 594f, 628f, 614f)
                lineTo(740f, 760f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 570f)
                close()
                moveTo(220f, 820f)
                lineTo(710f, 820f)
                lineTo(581f, 651f)
                quadTo(573.43f, 641.12f, 562.72f, 635.56f)
                quadTo(552f, 630f, 540f, 630f)
                lineTo(220f, 630f)
                lineTo(220f, 820f)
                close()
                moveTo(740f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 630f)
                lineTo(220f, 570f)
                lineTo(220f, 630f)
                close()
            }
        }.build()
        return _LabProfile!!
    }

@Suppress("ObjectPropertyName")
private var _LabProfile: ImageVector? = null

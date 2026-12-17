package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Diagnosis: ImageVector
    get() {
        if (_Diagnosis != null) {
            return _Diagnosis!!
        }
        _Diagnosis = ImageVector.Builder(
            name = "Diagnosis",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 750f)
                lineTo(610f, 750f)
                quadTo(623f, 750f, 631.5f, 741.5f)
                quadTo(640f, 733f, 640f, 720f)
                quadTo(640f, 707f, 631.5f, 698.5f)
                quadTo(623f, 690f, 610f, 690f)
                lineTo(350f, 690f)
                quadTo(337f, 690f, 328.5f, 698.5f)
                quadTo(320f, 707f, 320f, 720f)
                quadTo(320f, 733f, 328.5f, 741.5f)
                quadTo(337f, 750f, 350f, 750f)
                close()
                moveTo(350f, 630f)
                lineTo(610f, 630f)
                quadTo(623f, 630f, 631.5f, 621.5f)
                quadTo(640f, 613f, 640f, 600f)
                quadTo(640f, 587f, 631.5f, 578.5f)
                quadTo(623f, 570f, 610f, 570f)
                lineTo(350f, 570f)
                quadTo(337f, 570f, 328.5f, 578.5f)
                quadTo(320f, 587f, 320f, 600f)
                quadTo(320f, 613f, 328.5f, 621.5f)
                quadTo(337f, 630f, 350f, 630f)
                close()
                moveTo(480f, 248f)
                quadTo(465f, 229f, 449f, 219.5f)
                quadTo(433f, 210f, 408f, 210f)
                quadTo(376f, 210f, 353f, 233f)
                quadTo(330f, 256f, 330f, 288f)
                quadTo(330f, 340f, 377.5f, 383.5f)
                quadTo(425f, 427f, 460f, 458f)
                quadTo(468f, 466f, 480f, 466f)
                quadTo(492f, 466f, 500f, 458f)
                quadTo(535f, 427f, 582.5f, 383f)
                quadTo(630f, 339f, 630f, 288f)
                quadTo(630f, 256f, 607f, 233f)
                quadTo(584f, 210f, 552f, 210f)
                quadTo(527f, 210f, 511f, 219.5f)
                quadTo(495f, 229f, 480f, 248f)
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
            }
        }.build()
        return _Diagnosis!!
    }

@Suppress("ObjectPropertyName")
private var _Diagnosis: ImageVector? = null

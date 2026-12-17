package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Diagnosis: ImageVector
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
                quadTo(622.75f, 750f, 631.38f, 741.32f)
                quadTo(640f, 732.65f, 640f, 719.82f)
                quadTo(640f, 707f, 631.38f, 698.5f)
                quadTo(622.75f, 690f, 610f, 690f)
                lineTo(350f, 690f)
                quadTo(337.25f, 690f, 328.63f, 698.68f)
                quadTo(320f, 707.35f, 320f, 720.18f)
                quadTo(320f, 733f, 328.63f, 741.5f)
                quadTo(337.25f, 750f, 350f, 750f)
                close()
                moveTo(350f, 630f)
                lineTo(610f, 630f)
                quadTo(622.75f, 630f, 631.38f, 621.32f)
                quadTo(640f, 612.65f, 640f, 599.82f)
                quadTo(640f, 587f, 631.38f, 578.5f)
                quadTo(622.75f, 570f, 610f, 570f)
                lineTo(350f, 570f)
                quadTo(337.25f, 570f, 328.63f, 578.68f)
                quadTo(320f, 587.35f, 320f, 600.18f)
                quadTo(320f, 613f, 328.63f, 621.5f)
                quadTo(337.25f, 630f, 350f, 630f)
                close()
                moveTo(480f, 248f)
                quadTo(465f, 229f, 449f, 219.5f)
                quadTo(433f, 210f, 408f, 210f)
                quadTo(376.09f, 210f, 353.05f, 233.05f)
                quadTo(330f, 256.09f, 330f, 288f)
                quadTo(330f, 340f, 377.5f, 383.5f)
                quadTo(425f, 427f, 460f, 458f)
                quadTo(468.19f, 466f, 480.09f, 466f)
                quadTo(492f, 466f, 500f, 458f)
                quadTo(535f, 427f, 582.5f, 383f)
                quadTo(630f, 339f, 630f, 288f)
                quadTo(630f, 256.09f, 606.95f, 233.05f)
                quadTo(583.91f, 210f, 552f, 210f)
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
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _Diagnosis!!
    }

@Suppress("ObjectPropertyName")
private var _Diagnosis: ImageVector? = null

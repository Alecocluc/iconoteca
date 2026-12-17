package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Diagnosis: ImageVector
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
                moveTo(320f, 750f)
                lineTo(640f, 750f)
                lineTo(640f, 690f)
                lineTo(320f, 690f)
                lineTo(320f, 750f)
                close()
                moveTo(320f, 630f)
                lineTo(640f, 630f)
                lineTo(640f, 570f)
                lineTo(320f, 570f)
                lineTo(320f, 630f)
                close()
                moveTo(480f, 476f)
                quadTo(544f, 418f, 587f, 378f)
                quadTo(630f, 338f, 630f, 288f)
                quadTo(630f, 256.09f, 606.95f, 233.05f)
                quadTo(583.91f, 210f, 552f, 210f)
                quadTo(527f, 210f, 511f, 219.5f)
                quadTo(495f, 229f, 480f, 248f)
                quadTo(465f, 229f, 449f, 219.5f)
                quadTo(433f, 210f, 408f, 210f)
                quadTo(376.09f, 210f, 353.05f, 233.05f)
                quadTo(330f, 256.09f, 330f, 288f)
                quadTo(330f, 338f, 371.5f, 376.5f)
                quadTo(413f, 415f, 480f, 476f)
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

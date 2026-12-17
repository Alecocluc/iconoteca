package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MedicalServices: ImageVector
    get() {
        if (_MedicalServices != null) {
            return _MedicalServices!!
        }
        _MedicalServices = ImageVector.Builder(
            name = "MedicalServices",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 590f)
                lineTo(450f, 680f)
                quadTo(450f, 692.75f, 458.68f, 701.37f)
                quadTo(467.35f, 710f, 480.18f, 710f)
                quadTo(493f, 710f, 501.5f, 701.37f)
                quadTo(510f, 692.75f, 510f, 680f)
                lineTo(510f, 590f)
                lineTo(600f, 590f)
                quadTo(612.75f, 590f, 621.38f, 581.32f)
                quadTo(630f, 572.65f, 630f, 559.82f)
                quadTo(630f, 547f, 621.38f, 538.5f)
                quadTo(612.75f, 530f, 600f, 530f)
                lineTo(510f, 530f)
                lineTo(510f, 440f)
                quadTo(510f, 427.25f, 501.32f, 418.62f)
                quadTo(492.65f, 410f, 479.82f, 410f)
                quadTo(467f, 410f, 458.5f, 418.62f)
                quadTo(450f, 427.25f, 450f, 440f)
                lineTo(450f, 530f)
                lineTo(360f, 530f)
                quadTo(347.25f, 530f, 338.63f, 538.68f)
                quadTo(330f, 547.35f, 330f, 560.18f)
                quadTo(330f, 573f, 338.63f, 581.5f)
                quadTo(347.25f, 590f, 360f, 590f)
                lineTo(450f, 590f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 140f)
                quadTo(320f, 116f, 338f, 98f)
                quadTo(356f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604f, 80f, 622f, 98f)
                quadTo(640f, 116f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 820f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 300f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _MedicalServices!!
    }

@Suppress("ObjectPropertyName")
private var _MedicalServices: ImageVector? = null

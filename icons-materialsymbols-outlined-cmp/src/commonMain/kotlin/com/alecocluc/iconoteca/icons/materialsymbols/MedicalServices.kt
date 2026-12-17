package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MedicalServices: ImageVector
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
                moveTo(450f, 590f)
                lineTo(450f, 710f)
                lineTo(510f, 710f)
                lineTo(510f, 590f)
                lineTo(630f, 590f)
                lineTo(630f, 530f)
                lineTo(510f, 530f)
                lineTo(510f, 410f)
                lineTo(450f, 410f)
                lineTo(450f, 530f)
                lineTo(330f, 530f)
                lineTo(330f, 590f)
                lineTo(450f, 590f)
                close()
            }
        }.build()
        return _MedicalServices!!
    }

@Suppress("ObjectPropertyName")
private var _MedicalServices: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MedicalServices: ImageVector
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
                moveTo(80f, 880f)
                lineTo(80f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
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

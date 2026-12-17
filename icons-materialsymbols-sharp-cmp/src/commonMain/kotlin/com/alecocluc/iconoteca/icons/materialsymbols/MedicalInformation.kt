package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MedicalInformation: ImageVector
    get() {
        if (_MedicalInformation != null) {
            return _MedicalInformation!!
        }
        _MedicalInformation = ImageVector.Builder(
            name = "MedicalInformation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 720f)
                lineTo(350f, 720f)
                lineTo(350f, 630f)
                lineTo(440f, 630f)
                lineTo(440f, 570f)
                lineTo(350f, 570f)
                lineTo(350f, 480f)
                lineTo(290f, 480f)
                lineTo(290f, 570f)
                lineTo(200f, 570f)
                lineTo(200f, 630f)
                lineTo(290f, 630f)
                lineTo(290f, 720f)
                close()
                moveTo(520f, 570f)
                lineTo(760f, 570f)
                lineTo(760f, 530f)
                lineTo(520f, 530f)
                lineTo(520f, 570f)
                close()
                moveTo(520f, 690f)
                lineTo(680f, 690f)
                lineTo(680f, 650f)
                lineTo(520f, 650f)
                lineTo(520f, 690f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 280f)
                lineTo(390f, 280f)
                lineTo(390f, 80f)
                lineTo(570f, 80f)
                lineTo(570f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 430f)
                lineTo(390f, 430f)
                lineTo(390f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 820f)
                close()
                moveTo(450f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 140f)
                lineTo(450f, 140f)
                lineTo(450f, 370f)
                close()
                moveTo(480f, 580f)
                close()
            }
        }.build()
        return _MedicalInformation!!
    }

@Suppress("ObjectPropertyName")
private var _MedicalInformation: ImageVector? = null

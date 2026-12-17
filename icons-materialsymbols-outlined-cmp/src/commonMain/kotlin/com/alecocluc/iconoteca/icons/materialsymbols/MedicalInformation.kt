package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MedicalInformation: ImageVector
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
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 340f)
                quadTo(80f, 316f, 98f, 298f)
                quadTo(116f, 280f, 140f, 280f)
                lineTo(390f, 280f)
                lineTo(390f, 140f)
                quadTo(390f, 116f, 408f, 98f)
                quadTo(426f, 80f, 450.41f, 80f)
                lineTo(509.59f, 80f)
                quadTo(534f, 80f, 552f, 98f)
                quadTo(570f, 116f, 570f, 140f)
                lineTo(570f, 280f)
                lineTo(820f, 280f)
                quadTo(844f, 280f, 862f, 298f)
                quadTo(880f, 316f, 880f, 340f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 370f)
                quadTo(570f, 398f, 552f, 414f)
                quadTo(534f, 430f, 509.59f, 430f)
                lineTo(450.41f, 430f)
                quadTo(426f, 430f, 408f, 414f)
                quadTo(390f, 398f, 390f, 370f)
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

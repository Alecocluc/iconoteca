package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Cooking: ImageVector
    get() {
        if (_Cooking != null) {
            return _Cooking!!
        }
        _Cooking = ImageVector.Builder(
            name = "Cooking",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 840f)
                lineTo(390f, 710f)
                lineTo(80f, 710f)
                lineTo(80f, 650f)
                lineTo(390f, 650f)
                quadTo(414.75f, 650f, 432.38f, 667.62f)
                quadTo(450f, 685.25f, 450f, 710f)
                lineTo(450f, 840f)
                lineTo(390f, 840f)
                close()
                moveTo(510f, 840f)
                lineTo(510f, 710f)
                quadTo(510f, 685.25f, 527.63f, 667.62f)
                quadTo(545.25f, 650f, 570f, 650f)
                lineTo(880f, 650f)
                lineTo(880f, 710f)
                lineTo(570f, 710f)
                lineTo(570f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(230f, 590f)
                quadTo(184.17f, 590f, 152.08f, 557.92f)
                quadTo(120f, 525.83f, 120f, 480f)
                lineTo(120f, 300f)
                lineTo(840f, 300f)
                lineTo(840f, 480f)
                quadTo(840f, 525.83f, 807.92f, 557.92f)
                quadTo(775.83f, 590f, 730f, 590f)
                lineTo(230f, 590f)
                close()
                moveTo(230f, 530f)
                lineTo(730f, 530f)
                quadTo(751.25f, 530f, 765.63f, 515.62f)
                quadTo(780f, 501.25f, 780f, 480f)
                lineTo(780f, 360f)
                lineTo(180f, 360f)
                lineTo(180f, 480f)
                quadTo(180f, 501.25f, 194.38f, 515.62f)
                quadTo(208.75f, 530f, 230f, 530f)
                close()
                moveTo(120f, 260f)
                lineTo(120f, 200f)
                lineTo(370f, 200f)
                lineTo(370f, 150f)
                quadTo(370f, 137.25f, 378.63f, 128.62f)
                quadTo(387.25f, 120f, 400f, 120f)
                lineTo(560f, 120f)
                quadTo(572.75f, 120f, 581.38f, 128.62f)
                quadTo(590f, 137.25f, 590f, 150f)
                lineTo(590f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 260f)
                lineTo(120f, 260f)
                close()
                moveTo(180f, 530f)
                lineTo(180f, 360f)
                lineTo(180f, 530f)
                close()
            }
        }.build()
        return _Cooking!!
    }

@Suppress("ObjectPropertyName")
private var _Cooking: ImageVector? = null

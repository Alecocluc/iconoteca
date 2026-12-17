package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Robot: ImageVector
    get() {
        if (_Robot != null) {
            return _Robot!!
        }
        _Robot = ImageVector.Builder(
            name = "Robot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(409.5f, 449.41f)
                quadTo(430f, 428.82f, 430f, 399.91f)
                quadTo(430f, 371f, 409.41f, 350.5f)
                quadTo(388.82f, 330f, 359.91f, 330f)
                quadTo(331f, 330f, 310.5f, 350.59f)
                quadTo(290f, 371.18f, 290f, 400.09f)
                quadTo(290f, 429f, 310.59f, 449.5f)
                quadTo(331.18f, 470f, 360.09f, 470f)
                quadTo(389f, 470f, 409.5f, 449.41f)
                close()
                moveTo(649.5f, 449.41f)
                quadTo(670f, 428.82f, 670f, 399.91f)
                quadTo(670f, 371f, 649.41f, 350.5f)
                quadTo(628.82f, 330f, 599.91f, 330f)
                quadTo(571f, 330f, 550.5f, 350.59f)
                quadTo(530f, 371.18f, 530f, 400.09f)
                quadTo(530f, 429f, 550.59f, 449.5f)
                quadTo(571.18f, 470f, 600.09f, 470f)
                quadTo(629f, 470f, 649.5f, 449.41f)
                close()
                moveTo(350f, 840f)
                lineTo(350f, 670f)
                lineTo(450f, 670f)
                lineTo(450f, 840f)
                lineTo(350f, 840f)
                close()
                moveTo(510f, 840f)
                lineTo(510f, 670f)
                lineTo(610f, 670f)
                lineTo(610f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 360f)
                quadTo(120f, 260f, 190f, 190f)
                quadTo(260f, 120f, 360f, 120f)
                lineTo(600f, 120f)
                quadTo(700f, 120f, 770f, 190f)
                quadTo(840f, 260f, 840f, 360f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(670f, 840f)
                lineTo(670f, 670f)
                quadTo(670f, 645.25f, 652.38f, 627.62f)
                quadTo(634.75f, 610f, 610f, 610f)
                lineTo(350f, 610f)
                quadTo(325.25f, 610f, 307.63f, 627.62f)
                quadTo(290f, 645.25f, 290f, 670f)
                lineTo(290f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _Robot!!
    }

@Suppress("ObjectPropertyName")
private var _Robot: ImageVector? = null

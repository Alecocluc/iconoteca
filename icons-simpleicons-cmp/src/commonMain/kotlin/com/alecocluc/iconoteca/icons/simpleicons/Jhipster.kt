package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jhipster: ImageVector
    get() {
        if (_Jhipster != null) {
            return _Jhipster!!
        }
        _Jhipster = ImageVector.Builder(
            name = "Jhipster",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.709f, 7.171f)
                curveToRelative(-2.455f, -0.029f, -6.332f, 1.749f, -8.684f, 2.962f)
                curveToRelative(-3.434f, -1.75f, -10.178f, -4.729f, -10.942f, -1.54f)
                curveToRelative(-1.03f, 4.297f, -2.187f, 7.563f, 0.985f, 8.167f)
                curveToRelative(2.207f, 0.42f, 7.122f, -2.43f, 9.912f, -4.205f)
                curveToRelative(2.78f, 1.771f, 7.746f, 4.66f, 9.96f, 4.231f)
                curveToRelative(3.168f, -0.616f, 2f, -3.896f, 0.961f, -8.208f)
                curveToRelative(-0.24f, -1f, -1.067f, -1.394f, -2.192f, -1.407f)
                close()
            }
        }.build()
        return _Jhipster!!
    }

@Suppress("ObjectPropertyName")
private var _Jhipster: ImageVector? = null

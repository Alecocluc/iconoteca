package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Kaggle: ImageVector
    get() {
        if (_Kaggle != null) {
            return _Kaggle!!
        }
        _Kaggle = ImageVector.Builder(
            name = "Kaggle",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304.2f, 501.5f)
                lineTo(158.4f, 320.3f)
                lineTo(298.2f, 185f)
                curveToRelative(2.6f, -2.7f, 1.7f, -10.5f, -5.3f, -10.5f)
                lineToRelative(-69.2f, 0f)
                curveToRelative(-3.5f, 0f, -7f, 1.8f, -10.5f, 5.3f)
                lineToRelative(-132.3f, 133.7f)
                lineToRelative(0f, -306f)
                curveToRelative(0f, -5f, -2.5f, -7.5f, -7.5f, -7.5f)
                lineTo(21.5f, 0f)
                curveTo(16.5f, 0f, 14f, 2.5f, 14f, 7.5f)
                lineToRelative(0f, 497f)
                curveToRelative(0f, 5f, 2.5f, 7.5f, 7.5f, 7.5f)
                lineToRelative(51.9f, 0f)
                curveToRelative(5f, 0f, 7.5f, -2.5f, 7.5f, -7.5f)
                lineToRelative(0f, -109f)
                lineToRelative(30.8f, -29.3f)
                lineToRelative(110.5f, 140.6f)
                curveToRelative(3f, 3.5f, 6.5f, 5.3f, 10.5f, 5.3f)
                lineToRelative(66.9f, 0f)
                curveToRelative(3.5f, 0f, 5.5f, -1f, 6f, -3f)
                lineToRelative(-1.4f, -7.6f)
                close()
            }
        }.build()
        return _Kaggle!!
    }

@Suppress("ObjectPropertyName")
private var _Kaggle: ImageVector? = null

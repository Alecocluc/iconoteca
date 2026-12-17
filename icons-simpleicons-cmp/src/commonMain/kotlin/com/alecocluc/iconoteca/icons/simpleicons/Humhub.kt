package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Humhub: ImageVector
    get() {
        if (_Humhub != null) {
            return _Humhub!!
        }
        _Humhub = ImageVector.Builder(
            name = "Humhub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.709f, 7.7807f)
                curveToRelative(0.1014f, -1.6778f, -0.888f, -3.2298f, -2.4515f, -3.8452f)
                lineTo(11.9448f, 0.2695f)
                curveToRelative(-1.5655f, -0.616f, -3.3488f, -0.152f, -4.418f, 1.1463f)
                lineToRelative(-6.36f, 7.731f)
                curveTo(0.0988f, 10.4444f, -0.01f, 12.2912f, 0.8934f, 13.7087f)
                lineToRelative(5.387f, 8.4632f)
                curveToRelative(0.9035f, 1.4175f, 2.6273f, 2.1289f, 4.2557f, 1.7076f)
                lineToRelative(9.6853f, -2.5096f)
                curveToRelative(1.627f, -0.4213f, 2.7889f, -1.88f, 2.8903f, -3.5591f)
                lineToRelative(0.0879f, -2.1924f)
                reflectiveCurveToRelative(0.1657f, -1.3038f, -1.3694f, -1.3255f)
                curveToRelative(-1.1307f, -0.0149f, -0.9867f, 0.9616f, -1.9753f, 1.5676f)
                curveToRelative(-0.7933f, 0.4862f, -3.3583f, 0.7263f, -4.0237f, -1.93f)
                curveToRelative(0f, 0f, -0.7784f, -2.3331f, 0.704f, -4.4944f)
                curveToRelative(1.481f, -2.1613f, 3.1675f, -1.0124f, 3.8255f, -0.0967f)
                curveToRelative(1.3099f, 1.8238f, 3.252f, 0.9866f, 3.2386f, -0.3828f)
                close()
            }
        }.build()
        return _Humhub!!
    }

@Suppress("ObjectPropertyName")
private var _Humhub: ImageVector? = null

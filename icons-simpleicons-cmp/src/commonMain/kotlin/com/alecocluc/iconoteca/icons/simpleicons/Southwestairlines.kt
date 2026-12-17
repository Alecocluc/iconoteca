package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Southwestairlines: ImageVector
    get() {
        if (_Southwestairlines != null) {
            return _Southwestairlines!!
        }
        _Southwestairlines = ImageVector.Builder(
            name = "Southwestairlines",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.163f, 2.419f)
                curveTo(21.038f, 1.219f, 19.35f, 0.58f, 17.437f, 0.58f)
                curveToRelative(-2.062f, 0f, -3.637f, 0.675f, -4.725f, 1.275f)
                curveToRelative(2.063f, 1.163f, 6.526f, 3.75f, 11.175f, 7.163f)
                curveToRelative(0.075f, -0.45f, 0.113f, -0.938f, 0.113f, -1.388f)
                curveToRelative(-0.038f, -2.175f, -0.675f, -4.012f, -1.837f, -5.212f)
                close()
                moveToRelative(1.35f, 8.212f)
                curveTo(18.186f, 6.244f, 15f, 4.031f, 11.55f, 1.97f)
                curveTo(10.612f, 1.406f, 8.775f, 0.58f, 6.675f, 0.58f)
                curveTo(4.688f, 0.581f, 3f, 1.22f, 1.837f, 2.42f)
                curveTo(1.087f, 3.206f, 0.563f, 4.18f, 0.262f, 5.38f)
                curveTo(3f, 7.294f, 10.462f, 12.656f, 18f, 18.581f)
                curveToRelative(2.512f, -2.362f, 4.613f, -5.1f, 5.512f, -7.95f)
                close()
                moveTo(0f, 7.781f)
                curveToRelative(0f, 6.15f, 6.487f, 11.85f, 12f, 15.638f)
                curveToRelative(1.575f, -1.088f, 3.225f, -2.325f, 4.8f, -3.713f)
                arcTo(736.871f, 736.871f, 0f, false, false, 0.15f, 6.131f)
                curveTo(0.038f, 6.62f, 0f, 7.181f, 0f, 7.781f)
                close()
            }
        }.build()
        return _Southwestairlines!!
    }

@Suppress("ObjectPropertyName")
private var _Southwestairlines: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Umbrella: ImageVector
    get() {
        if (_Umbrella != null) {
            return _Umbrella!!
        }
        _Umbrella = ImageVector.Builder(
            name = "Umbrella",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 126.79f)
                arcTo(110.43f, 110.43f, 0f, false, false, 53.11f, 55.22f)
                arcToRelative(109.51f, 109.51f, 0f, false, false, -35.06f, 71.57f)
                arcTo(14f, 14f, 0f, false, false, 32f, 142f)
                horizontalLineToRelative(90f)
                verticalLineToRelative(58f)
                arcToRelative(30f, 30f, 0f, false, false, 60f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                verticalLineTo(142f)
                horizontalLineToRelative(90f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -15.21f)
                close()
                moveTo(94.11f, 130f)
                curveTo(95.8f, 78.79f, 118.81f, 49.84f, 128f, 40.27f)
                curveToRelative(9.2f, 9.58f, 32.2f, 38.53f, 33.89f, 89.73f)
                close()
                moveToRelative(-63.57f, -0.65f)
                arcToRelative(2f, 2f, 0f, false, true, -0.53f, -1.56f)
                arcToRelative(98.14f, 98.14f, 0f, false, true, 82.91f, -88.62f)
                curveToRelative(-12f, 15f, -29.43f, 44.44f, -30.83f, 90.83f)
                horizontalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 30.54f, 129.35f)
                close()
                moveToRelative(194.92f, 0f)
                arcTo(2f, 2f, 0f, false, true, 224f, 130f)
                horizontalLineTo(173.91f)
                curveToRelative(-1.4f, -46.39f, -18.81f, -75.87f, -30.83f, -90.83f)
                arcTo(98.14f, 98.14f, 0f, false, true, 226f, 127.79f)
                arcTo(2f, 2f, 0f, false, true, 225.46f, 129.35f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null

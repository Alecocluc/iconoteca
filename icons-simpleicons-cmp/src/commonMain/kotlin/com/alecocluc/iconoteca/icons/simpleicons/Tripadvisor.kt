package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tripadvisor: ImageVector
    get() {
        if (_Tripadvisor != null) {
            return _Tripadvisor!!
        }
        _Tripadvisor = ImageVector.Builder(
            name = "Tripadvisor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.006f, 4.295f)
                curveToRelative(-2.67f, 0f, -5.338f, 0.784f, -7.645f, 2.353f)
                horizontalLineTo(0f)
                lineToRelative(1.963f, 2.135f)
                arcToRelative(5.997f, 5.997f, 0f, false, false, 4.04f, 10.43f)
                arcToRelative(5.976f, 5.976f, 0f, false, false, 4.075f, -1.6f)
                lineTo(12f, 19.705f)
                lineToRelative(1.922f, -2.09f)
                arcToRelative(5.972f, 5.972f, 0f, false, false, 4.072f, 1.598f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -5.998f)
                arcToRelative(5.982f, 5.982f, 0f, false, false, -1.957f, -4.432f)
                lineTo(24f, 6.648f)
                horizontalLineToRelative(-4.35f)
                arcToRelative(13.573f, 13.573f, 0f, false, false, -7.644f, -2.353f)
                close()
                moveTo(12f, 6.255f)
                curveToRelative(1.531f, 0f, 3.063f, 0.303f, 4.504f, 0.903f)
                curveTo(13.943f, 8.138f, 12f, 10.43f, 12f, 13.1f)
                curveToRelative(0f, -2.671f, -1.942f, -4.962f, -4.504f, -5.942f)
                arcTo(11.72f, 11.72f, 0f, false, true, 12f, 6.256f)
                close()
                moveTo(6.002f, 9.157f)
                arcToRelative(4.059f, 4.059f, 0f, true, true, 0f, 8.118f)
                arcToRelative(4.059f, 4.059f, 0f, false, true, 0f, -8.118f)
                close()
                moveToRelative(11.992f, 0.002f)
                arcToRelative(4.057f, 4.057f, 0f, true, true, 0.003f, 8.115f)
                arcToRelative(4.057f, 4.057f, 0f, false, true, -0.003f, -8.115f)
                close()
                moveToRelative(-11.992f, 1.93f)
                arcToRelative(2.128f, 2.128f, 0f, false, false, 0f, 4.256f)
                arcToRelative(2.128f, 2.128f, 0f, false, false, 0f, -4.256f)
                close()
                moveToRelative(11.992f, 0f)
                arcToRelative(2.128f, 2.128f, 0f, false, false, 0f, 4.256f)
                arcToRelative(2.128f, 2.128f, 0f, false, false, 0f, -4.256f)
                close()
            }
        }.build()
        return _Tripadvisor!!
    }

@Suppress("ObjectPropertyName")
private var _Tripadvisor: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Megaphone: ImageVector
    get() {
        if (_Megaphone != null) {
            return _Megaphone!!
        }
        _Megaphone = ImageVector.Builder(
            name = "Megaphone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 120f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, -52f, -52f)
                horizontalLineTo(152.32f)
                curveToRelative(-3.44f, -0.21f, -52.6f, -4f, -99.46f, -43.3f)
                arcTo(20f, 20f, 0f, false, false, 20f, 40f)
                verticalLineTo(200f)
                arcToRelative(19.8f, 19.8f, 0f, false, false, 11.54f, 18.12f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 21.32f, -2.81f)
                arcTo(192.92f, 192.92f, 0f, false, true, 136f, 174.47f)
                verticalLineToRelative(26.2f)
                arcToRelative(20f, 20f, 0f, false, false, 8.9f, 16.64f)
                arcToRelative(11.35f, 11.35f, 0f, false, false, 1.39f, 0.8f)
                lineToRelative(14.44f, 7.06f)
                arcTo(20f, 20f, 0f, false, false, 190.37f, 213f)
                lineToRelative(11.09f, -41.82f)
                arcTo(52.07f, 52.07f, 0f, false, false, 244f, 120f)
                close()
                moveTo(44f, 191.63f)
                verticalLineTo(48.4f)
                curveToRelative(36.17f, 28.07f, 72.17f, 38.1f, 92f, 41.66f)
                verticalLineTo(150f)
                curveTo(116.17f, 153.52f, 80.17f, 163.55f, 44f, 191.63f)
                close()
                moveTo(168.39f, 202.2f)
                lineTo(160f, 198.1f)
                verticalLineTo(172f)
                horizontalLineToRelative(16.4f)
                close()
                moveTo(192f, 148f)
                horizontalLineTo(160f)
                verticalLineTo(92f)
                horizontalLineToRelative(32f)
                arcToRelative(28f, 28f, 0f, true, true, 0f, 56f)
                close()
            }
        }.build()
        return _Megaphone!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone: ImageVector? = null

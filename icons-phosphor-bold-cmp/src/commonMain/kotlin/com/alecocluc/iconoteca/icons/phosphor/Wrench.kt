package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Wrench: ImageVector
    get() {
        if (_Wrench != null) {
            return _Wrench!!
        }
        _Wrench = ImageVector.Builder(
            name = "Wrench",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.47f, 67.5f)
                arcToRelative(12f, 12f, 0f, false, false, -19.26f, -4.32f)
                lineTo(172.43f, 99f)
                lineToRelative(-12.68f, -2.72f)
                lineTo(157f, 83.57f)
                lineToRelative(35.79f, -38.78f)
                arcToRelative(12f, 12f, 0f, false, false, -4.32f, -19.26f)
                arcTo(76f, 76f, 0f, false, false, 89.24f, 123.8f)
                lineTo(31.17f, 174f)
                curveToRelative(-0.22f, 0.19f, -0.44f, 0.39f, -0.64f, 0.6f)
                arcToRelative(36f, 36f, 0f, false, false, 50.91f, 50.91f)
                curveToRelative(0.21f, -0.2f, 0.41f, -0.42f, 0.6f, -0.64f)
                lineToRelative(50.16f, -58.07f)
                arcTo(76f, 76f, 0f, false, false, 230.47f, 67.5f)
                close()
                moveTo(160f, 148f)
                arcToRelative(52.1f, 52.1f, 0f, false, true, -25.13f, -6.46f)
                arcTo(12f, 12f, 0f, false, false, 120f, 144.2f)
                lineTo(64.21f, 208.75f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(111.8f, 136f)
                arcToRelative(12f, 12f, 0f, false, false, 2.65f, -14.89f)
                arcTo(52f, 52f, 0f, false, true, 160f, 44f)
                horizontalLineToRelative(0.89f)
                lineTo(135.17f, 71.87f)
                arcToRelative(12f, 12f, 0f, false, false, -2.91f, 10.65f)
                lineToRelative(5.66f, 26.35f)
                arcToRelative(12f, 12f, 0f, false, false, 9.21f, 9.21f)
                lineToRelative(26.35f, 5.66f)
                arcToRelative(12f, 12f, 0f, false, false, 10.65f, -2.91f)
                lineTo(212f, 95.12f)
                curveToRelative(0f, 0.3f, 0f, 0.59f, 0f, 0.89f)
                arcTo(52.06f, 52.06f, 0f, false, true, 160f, 148f)
                close()
            }
        }.build()
        return _Wrench!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench: ImageVector? = null

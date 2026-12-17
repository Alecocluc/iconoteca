package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Wrench: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 96f)
                arcToRelative(64f, 64f, 0f, false, true, -94.94f, 56f)
                lineTo(73f, 217f)
                arcTo(24f, 24f, 0f, false, true, 39f, 183f)
                lineTo(104f, 126.94f)
                arcToRelative(64f, 64f, 0f, false, true, 80f, -90.29f)
                lineTo(144f, 80f)
                lineToRelative(5.66f, 26.34f)
                lineTo(176f, 112f)
                lineToRelative(43.35f, -40f)
                arcTo(63.8f, 63.8f, 0f, false, true, 224f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.76f, 69f)
                arcToRelative(8f, 8f, 0f, false, false, -12.84f, -2.88f)
                lineToRelative(-40.3f, 37.19f)
                lineToRelative(-17.23f, -3.7f)
                lineToRelative(-3.7f, -17.23f)
                lineToRelative(37.19f, -40.3f)
                arcTo(8f, 8f, 0f, false, false, 187f, 29.24f)
                arcTo(72f, 72f, 0f, false, false, 88f, 96f)
                arcTo(72.34f, 72.34f, 0f, false, false, 94f, 124.94f)
                lineTo(33.79f, 177f)
                curveToRelative(-0.15f, 0.12f, -0.29f, 0.26f, -0.43f, 0.39f)
                arcToRelative(32f, 32f, 0f, false, false, 45.26f, 45.26f)
                curveToRelative(0.13f, -0.13f, 0.27f, -0.28f, 0.39f, -0.42f)
                lineTo(131.06f, 162f)
                arcTo(72f, 72f, 0f, false, false, 232f, 96f)
                arcTo(71.56f, 71.56f, 0f, false, false, 226.76f, 69f)
                close()
                moveTo(160f, 152f)
                arcToRelative(56.14f, 56.14f, 0f, false, true, -27.07f, -7f)
                arcToRelative(8f, 8f, 0f, false, false, -9.92f, 1.77f)
                lineTo(67.11f, 211.51f)
                arcToRelative(16f, 16f, 0f, false, true, -22.62f, -22.62f)
                lineTo(109.18f, 133f)
                arcToRelative(8f, 8f, 0f, false, false, 1.77f, -9.93f)
                arcToRelative(56f, 56f, 0f, false, true, 58.36f, -82.31f)
                lineToRelative(-31.2f, 33.81f)
                arcToRelative(8f, 8f, 0f, false, false, -1.94f, 7.1f)
                lineTo(141.83f, 108f)
                arcToRelative(8f, 8f, 0f, false, false, 6.14f, 6.14f)
                lineToRelative(26.35f, 5.66f)
                arcToRelative(8f, 8f, 0f, false, false, 7.1f, -1.94f)
                lineToRelative(33.81f, -31.2f)
                arcTo(56.06f, 56.06f, 0f, false, true, 160f, 152f)
                close()
            }
        }.build()
        return _Wrench!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench: ImageVector? = null

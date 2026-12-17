package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShuffleAngular: ImageVector
    get() {
        if (_ShuffleAngular != null) {
            return _ShuffleAngular!!
        }
        _ShuffleAngular = ImageVector.Builder(
            name = "ShuffleAngular",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(90.39f, 75.35f)
                lineTo(128f, 128f)
                lineTo(90.39f, 180.65f)
                arcTo(8f, 8f, 0f, false, true, 83.88f, 184f)
                horizontalLineTo(32f)
                verticalLineTo(72f)
                horizontalLineTo(83.88f)
                arcTo(8f, 8f, 0f, false, true, 90.39f, 75.35f)
                close()
                moveTo(172.12f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -6.51f, 3.35f)
                lineTo(128f, 128f)
                lineToRelative(37.61f, 52.65f)
                arcToRelative(8f, 8f, 0f, false, false, 6.51f, 3.35f)
                horizontalLineTo(232f)
                verticalLineTo(72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 178.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(212.69f, 192f)
                horizontalLineTo(172.12f)
                arcToRelative(16f, 16f, 0f, false, true, -13f, -6.7f)
                lineTo(83.88f, 80f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(83.88f)
                arcToRelative(16f, 16f, 0f, false, true, 13f, 6.7f)
                lineTo(172.12f, 176f)
                horizontalLineToRelative(40.57f)
                lineToRelative(-10.35f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                close()
                moveTo(143f, 107f)
                arcToRelative(8f, 8f, 0f, false, false, 11.16f, -1.86f)
                lineToRelative(18f, -25.12f)
                horizontalLineToRelative(40.57f)
                lineTo(202.34f, 90.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(212.69f, 64f)
                horizontalLineTo(172.12f)
                arcToRelative(16f, 16f, 0f, false, false, -13f, 6.7f)
                lineTo(141.15f, 95.82f)
                arcTo(8f, 8f, 0f, false, false, 143f, 107f)
                close()
                moveToRelative(-30f, 42f)
                arcToRelative(8f, 8f, 0f, false, false, -11.16f, 1.86f)
                lineTo(83.88f, 176f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(83.88f)
                arcToRelative(16f, 16f, 0f, false, false, 13f, -6.7f)
                lineToRelative(17.95f, -25.12f)
                arcTo(8f, 8f, 0f, false, false, 113f, 149f)
                close()
            }
        }.build()
        return _ShuffleAngular!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleAngular: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Shuffle: ImageVector
    get() {
        if (_Shuffle != null) {
            return _Shuffle!!
        }
        _Shuffle = ImageVector.Builder(
            name = "Shuffle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(107.14f, 98.8f)
                lineTo(128f, 128f)
                lineToRelative(-20.86f, 29.2f)
                arcTo(64f, 64f, 0f, false, true, 55.06f, 184f)
                horizontalLineTo(32f)
                verticalLineTo(72f)
                horizontalLineTo(55.06f)
                arcTo(64f, 64f, 0f, false, true, 107.14f, 98.8f)
                close()
                moveTo(200.94f, 72f)
                arcToRelative(64f, 64f, 0f, false, false, -52.08f, 26.8f)
                lineTo(128f, 128f)
                lineToRelative(20.86f, 29.2f)
                arcTo(64f, 64f, 0f, false, false, 200.94f, 184f)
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
                horizontalLineTo(200.94f)
                arcToRelative(72.12f, 72.12f, 0f, false, true, -58.59f, -30.15f)
                lineToRelative(-41.72f, -58.4f)
                arcTo(56.1f, 56.1f, 0f, false, false, 55.06f, 80f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(55.06f)
                arcToRelative(72.12f, 72.12f, 0f, false, true, 58.59f, 30.15f)
                lineToRelative(41.72f, 58.4f)
                arcTo(56.1f, 56.1f, 0f, false, false, 200.94f, 176f)
                horizontalLineToRelative(11.75f)
                lineToRelative(-10.35f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                close()
                moveTo(143f, 107f)
                arcToRelative(8f, 8f, 0f, false, false, 11.16f, -1.86f)
                lineToRelative(1.2f, -1.67f)
                arcTo(56.1f, 56.1f, 0f, false, true, 200.94f, 80f)
                horizontalLineToRelative(11.75f)
                lineTo(202.34f, 90.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(212.69f, 64f)
                horizontalLineTo(200.94f)
                arcToRelative(72.12f, 72.12f, 0f, false, false, -58.59f, 30.15f)
                lineToRelative(-1.2f, 1.67f)
                arcTo(8f, 8f, 0f, false, false, 143f, 107f)
                close()
                moveToRelative(-30f, 42f)
                arcToRelative(8f, 8f, 0f, false, false, -11.16f, 1.86f)
                lineToRelative(-1.2f, 1.67f)
                arcTo(56.1f, 56.1f, 0f, false, true, 55.06f, 176f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(55.06f)
                arcToRelative(72.12f, 72.12f, 0f, false, false, 58.59f, -30.15f)
                lineToRelative(1.2f, -1.67f)
                arcTo(8f, 8f, 0f, false, false, 113f, 149f)
                close()
            }
        }.build()
        return _Shuffle!!
    }

@Suppress("ObjectPropertyName")
private var _Shuffle: ImageVector? = null

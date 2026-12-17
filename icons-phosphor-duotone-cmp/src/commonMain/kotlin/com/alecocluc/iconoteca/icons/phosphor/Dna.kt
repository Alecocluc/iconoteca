package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Dna: ImageVector
    get() {
        if (_Dna != null) {
            return _Dna!!
        }
        _Dna = ImageVector.Builder(
            name = "Dna",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(103.8f, 140.1f)
                lineTo(128f, 128f)
                lineToRelative(24.2f, 12.1f)
                arcTo(72f, 72f, 0f, false, true, 192f, 204.5f)
                verticalLineTo(208f)
                horizontalLineTo(64f)
                verticalLineToRelative(-3.5f)
                arcTo(72f, 72f, 0f, false, true, 103.8f, 140.1f)
                close()
                moveTo(192f, 51.5f)
                verticalLineTo(48f)
                horizontalLineTo(64f)
                verticalLineToRelative(3.5f)
                arcToRelative(72f, 72f, 0f, false, false, 39.8f, 64.4f)
                lineTo(128f, 128f)
                lineToRelative(24.2f, -12.1f)
                arcTo(72f, 72f, 0f, false, false, 192f, 51.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(204.5f)
                arcToRelative(63.67f, 63.67f, 0f, false, false, -35.38f, -57.25f)
                lineToRelative(-48.4f, -24.19f)
                arcTo(79.58f, 79.58f, 0f, false, true, 56f, 51.5f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(51.5f)
                arcToRelative(63.67f, 63.67f, 0f, false, false, 35.38f, 57.25f)
                lineToRelative(48.4f, 24.19f)
                arcTo(79.58f, 79.58f, 0f, false, true, 200f, 204.5f)
                close()
                moveTo(160f, 200f)
                horizontalLineTo(72.17f)
                arcToRelative(63.59f, 63.59f, 0f, false, true, 3.23f, -16f)
                horizontalLineToRelative(72.71f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(83.46f)
                arcToRelative(63.71f, 63.71f, 0f, false, true, 14.65f, -15.08f)
                arcTo(8f, 8f, 0f, true, false, 88.64f, 140f)
                arcTo(80.27f, 80.27f, 0f, false, false, 56f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(192f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(40f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(87.83f)
                arcToRelative(63.59f, 63.59f, 0f, false, true, -3.23f, 16f)
                horizontalLineTo(107.89f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineToRelative(64.65f)
                arcToRelative(63.71f, 63.71f, 0f, false, true, -14.65f, 15.08f)
                arcToRelative(8f, 8f, 0f, false, false, 9.47f, 12.9f)
                arcTo(80.27f, 80.27f, 0f, false, false, 200f, 51.5f)
                verticalLineTo(24f)
                arcTo(8f, 8f, 0f, false, false, 192f, 16f)
                close()
            }
        }.build()
        return _Dna!!
    }

@Suppress("ObjectPropertyName")
private var _Dna: ImageVector? = null

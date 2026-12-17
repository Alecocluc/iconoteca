package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Dress: ImageVector
    get() {
        if (_Dress != null) {
            return _Dress!!
        }
        _Dress = ImageVector.Builder(
            name = "Dress",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 224f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -7.35f, -11.15f)
                lineTo(96f, 112f)
                lineTo(73.14f, 76.12f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -8.24f)
                lineTo(96f, 35.23f)
                lineTo(103f, 44f)
                arcToRelative(32f, 32f, 0f, false, false, 50f, 0f)
                lineToRelative(7f, -8.76f)
                lineToRelative(22.86f, 32.65f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 8.24f)
                lineTo(160f, 112f)
                lineToRelative(47.34f, 100.85f)
                arcTo(8f, 8f, 0f, false, true, 200f, 224f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.7f, 209.7f)
                arcToRelative(1.89f, 1.89f, 0f, false, false, -0.11f, -0.25f)
                lineToRelative(-45.48f, -96.86f)
                lineToRelative(20.5f, -32.18f)
                lineToRelative(0.11f, -0.18f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -16.46f)
                curveToRelative(-0.09f, -0.16f, -0.2f, -0.32f, -0.3f, -0.47f)
                lineTo(168f, 32.7f)
                verticalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(32.42f)
                lineTo(146.74f, 39f)
                arcToRelative(24f, 24f, 0f, false, true, -37.48f, 0f)
                lineTo(104f, 32.42f)
                verticalLineTo(8f)
                arcTo(8f, 8f, 0f, false, false, 88f, 8f)
                verticalLineTo(32.7f)
                lineTo(66.58f, 63.3f)
                curveToRelative(-0.1f, 0.15f, -0.21f, 0.31f, -0.3f, 0.47f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 16.46f)
                lineToRelative(0.11f, 0.18f)
                lineToRelative(20.5f, 32.18f)
                lineTo(41.41f, 209.45f)
                arcToRelative(1.89f, 1.89f, 0f, false, false, -0.11f, 0.25f)
                arcTo(16f, 16f, 0f, false, false, 56f, 232f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 14.71f, -22.3f)
                close()
                moveTo(80f, 72f)
                lineTo(96.43f, 48.57f)
                lineToRelative(0.33f, 0.42f)
                arcToRelative(40f, 40f, 0f, false, false, 62.48f, 0f)
                lineToRelative(0.33f, -0.42f)
                lineTo(176f, 72f)
                lineToRelative(-20.38f, 32f)
                horizontalLineTo(100.39f)
                close()
                moveTo(56f, 216f)
                lineToRelative(45.07f, -96f)
                horizontalLineToRelative(53.84f)
                lineTo(200f, 216f)
                close()
            }
        }.build()
        return _Dress!!
    }

@Suppress("ObjectPropertyName")
private var _Dress: ImageVector? = null

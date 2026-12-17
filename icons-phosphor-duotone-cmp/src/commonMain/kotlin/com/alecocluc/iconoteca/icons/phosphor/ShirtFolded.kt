package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShirtFolded: ImageVector
    get() {
        if (_ShirtFolded != null) {
            return _ShirtFolded!!
        }
        _ShirtFolded = ImageVector.Builder(
            name = "ShirtFolded",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 64f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(80f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 13.12f, 6.15f)
                lineTo(128f, 88f)
                lineToRelative(34.88f, 30.13f)
                arcTo(8f, 8f, 0f, false, false, 176f, 112f)
                verticalLineTo(56f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 208f, 64f)
                close()
                moveTo(96f, 40f)
                lineToRelative(32f, 48f)
                lineToRelative(32f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 48f)
                horizontalLineTo(179.31f)
                lineTo(165.66f, 34.34f)
                arcTo(8.08f, 8.08f, 0f, false, false, 160f, 32f)
                horizontalLineTo(96f)
                lineToRelative(-0.49f, 0f)
                lineToRelative(-0.23f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -4.89f, 2.29f)
                lineTo(76.69f, 48f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 64f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 200f, 48f)
                close()
                moveTo(168f, 59.31f)
                verticalLineTo(112f)
                lineTo(138.57f, 86.56f)
                lineToRelative(22.67f, -34f)
                close()
                moveTo(128f, 73.58f)
                lineTo(111f, 48f)
                horizontalLineToRelative(34.1f)
                close()
                moveToRelative(-33.24f, -21f)
                lineToRelative(22.67f, 34f)
                lineTo(88f, 112f)
                verticalLineTo(59.31f)
                close()
                moveTo(56f, 64f)
                horizontalLineTo(72f)
                verticalLineToRelative(48f)
                arcToRelative(15.85f, 15.85f, 0f, false, false, 9.21f, 14.49f)
                arcTo(16.1f, 16.1f, 0f, false, false, 88f, 128f)
                arcToRelative(15.89f, 15.89f, 0f, false, false, 10.2f, -3.73f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, 0.11f, -0.1f)
                lineTo(120f, 105.48f)
                verticalLineTo(216f)
                horizontalLineTo(56f)
                close()
                moveTo(200f, 216f)
                horizontalLineTo(136f)
                verticalLineTo(105.48f)
                lineToRelative(21.65f, 18.7f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, 0.11f, 0.1f)
                arcTo(15.89f, 15.89f, 0f, false, false, 168f, 128f)
                arcToRelative(16.1f, 16.1f, 0f, false, false, 6.83f, -1.54f)
                arcTo(15.85f, 15.85f, 0f, false, false, 184f, 112f)
                verticalLineTo(64f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _ShirtFolded!!
    }

@Suppress("ObjectPropertyName")
private var _ShirtFolded: ImageVector? = null

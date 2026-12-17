package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ShirtFolded: ImageVector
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
            ) {
                moveTo(200f, 48f)
                horizontalLineTo(179.31f)
                lineTo(165.66f, 34.34f)
                arcTo(8.07f, 8.07f, 0f, false, false, 160.05f, 32f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 2.34f)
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
                moveToRelative(-38.76f, 4.56f)
                lineTo(168f, 59.31f)
                verticalLineTo(112f)
                lineTo(138.57f, 86.56f)
                close()
                moveTo(88f, 59.31f)
                lineToRelative(6.76f, -6.75f)
                lineToRelative(22.67f, 34f)
                lineTo(88f, 112f)
                close()
                moveTo(120f, 216f)
                horizontalLineTo(56f)
                verticalLineTo(64f)
                horizontalLineTo(72f)
                verticalLineToRelative(48f)
                arcToRelative(15.85f, 15.85f, 0f, false, false, 9.21f, 14.49f)
                arcTo(16.1f, 16.1f, 0f, false, false, 88f, 128f)
                arcToRelative(15.89f, 15.89f, 0f, false, false, 10.2f, -3.73f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, 0.11f, -0.1f)
                lineTo(120f, 105.48f)
                close()
                moveTo(111f, 48f)
                horizontalLineToRelative(34.1f)
                lineTo(128f, 73.58f)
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

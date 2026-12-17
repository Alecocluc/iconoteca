package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DropHalf: ImageVector
    get() {
        if (_DropHalf != null) {
            return _DropHalf!!
        }
        _DropHalf = ImageVector.Builder(
            name = "DropHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171f, 50.37f)
                arcToRelative(250.18f, 250.18f, 0f, false, false, -40.73f, -37.65f)
                arcToRelative(4f, 4f, 0f, false, false, -4.58f, 0f)
                arcTo(250.18f, 250.18f, 0f, false, false, 85f, 50.37f)
                curveTo(58.17f, 81.21f, 44f, 113.58f, 44f, 144f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                curveTo(212f, 113.58f, 197.83f, 81.21f, 171f, 50.37f)
                close()
                moveTo(204f, 144f)
                arcToRelative(75.41f, 75.41f, 0f, false, true, -1f, 12f)
                horizontalLineTo(132f)
                verticalLineTo(132f)
                horizontalLineToRelative(71.21f)
                arcTo(93.38f, 93.38f, 0f, false, true, 204f, 144f)
                close()
                moveTo(190.14f, 92f)
                horizontalLineTo(132f)
                verticalLineTo(68f)
                horizontalLineToRelative(43f)
                arcTo(176.56f, 176.56f, 0f, false, true, 190.14f, 92f)
                close()
                moveTo(132f, 164f)
                horizontalLineToRelative(69.31f)
                arcToRelative(75.63f, 75.63f, 0f, false, true, -11.4f, 24f)
                horizontalLineTo(132f)
                close()
                moveToRelative(0f, -40f)
                verticalLineTo(100f)
                horizontalLineToRelative(62f)
                arcToRelative(120.07f, 120.07f, 0f, false, true, 7.88f, 24f)
                close()
                moveToRelative(33.1f, -68.23f)
                quadToRelative(1.77f, 2f, 3.59f, 4.23f)
                horizontalLineTo(132f)
                verticalLineTo(24.07f)
                arcTo(256.44f, 256.44f, 0f, false, true, 165.1f, 55.77f)
                close()
                moveTo(52f, 144f)
                curveToRelative(0f, -35.9f, 21.15f, -67.8f, 38.9f, -88.23f)
                arcTo(256.44f, 256.44f, 0f, false, true, 124f, 24.07f)
                verticalLineTo(219.89f)
                arcTo(76.09f, 76.09f, 0f, false, true, 52f, 144f)
                close()
                moveToRelative(80f, 75.89f)
                verticalLineTo(196f)
                horizontalLineToRelative(51.35f)
                arcTo(75.79f, 75.79f, 0f, false, true, 132f, 219.89f)
                close()
            }
        }.build()
        return _DropHalf!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalf: ImageVector? = null

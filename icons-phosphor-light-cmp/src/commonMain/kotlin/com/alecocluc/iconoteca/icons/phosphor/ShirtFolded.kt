package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShirtFolded: ImageVector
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
                moveTo(200f, 50f)
                horizontalLineTo(178.48f)
                lineTo(164.24f, 35.76f)
                arcTo(6f, 6f, 0f, false, false, 160f, 34f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -4.21f, 1.76f)
                lineTo(77.52f, 50f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 64f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 200f, 50f)
                close()
                moveToRelative(-30f, 8.49f)
                verticalLineTo(112f)
                arcToRelative(2f, 2f, 0f, false, true, -3.25f, 1.56f)
                lineTo(135.93f, 86.92f)
                lineToRelative(25f, -37.5f)
                close()
                moveTo(128f, 77.18f)
                lineTo(107.21f, 46f)
                horizontalLineToRelative(41.58f)
                close()
                moveTo(95.07f, 49.42f)
                lineToRelative(25f, 37.5f)
                lineTo(89.25f, 113.54f)
                arcTo(2f, 2f, 0f, false, true, 86f, 112f)
                verticalLineTo(58.49f)
                close()
                moveTo(54f, 216f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(74f)
                verticalLineToRelative(50f)
                arcToRelative(13.87f, 13.87f, 0f, false, false, 8.06f, 12.68f)
                arcTo(14.11f, 14.11f, 0f, false, false, 88f, 126f)
                arcTo(13.87f, 13.87f, 0f, false, false, 97f, 122.74f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(25f, -21.56f)
                verticalLineTo(218f)
                horizontalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 54f, 216f)
                close()
                moveToRelative(148f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(134f)
                verticalLineTo(101.11f)
                lineToRelative(25f, 21.56f)
                lineToRelative(0.08f, 0.07f)
                arcTo(13.87f, 13.87f, 0f, false, false, 168f, 126f)
                arcToRelative(14.08f, 14.08f, 0f, false, false, 6f, -1.35f)
                arcTo(13.87f, 13.87f, 0f, false, false, 182f, 112f)
                verticalLineTo(62f)
                horizontalLineToRelative(18f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _ShirtFolded!!
    }

@Suppress("ObjectPropertyName")
private var _ShirtFolded: ImageVector? = null

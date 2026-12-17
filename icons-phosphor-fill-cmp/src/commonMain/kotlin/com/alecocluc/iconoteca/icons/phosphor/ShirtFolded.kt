package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShirtFolded: ImageVector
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
                moveTo(201f, 48f)
                horizontalLineTo(179.35f)
                lineTo(165.66f, 34.34f)
                arcTo(8f, 8f, 0f, false, false, 160f, 32f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 2.34f)
                lineTo(76.65f, 48f)
                horizontalLineTo(55f)
                arcTo(15f, 15f, 0f, false, false, 40f, 63f)
                verticalLineTo(217f)
                arcToRelative(15f, 15f, 0f, false, false, 15f, 15f)
                horizontalLineToRelative(61f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(112.27f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineTo(228f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(61f)
                arcToRelative(15f, 15f, 0f, false, false, 15f, -15f)
                verticalLineTo(63f)
                arcTo(15f, 15f, 0f, false, false, 201f, 48f)
                close()
                moveTo(86.54f, 115.08f)
                arcTo(4f, 4f, 0f, false, true, 80f, 112f)
                verticalLineTo(67.31f)
                lineTo(95.24f, 52.07f)
                lineToRelative(23.47f, 35.21f)
                close()
                moveTo(128f, 88f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(0f)
                close()
                moveToRelative(48f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -2.3f, 3.63f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, -4.21f, -0.51f)
                lineToRelative(-32.2f, -27.82f)
                lineToRelative(23.47f, -35.21f)
                lineTo(176f, 67.31f)
                close()
            }
        }.build()
        return _ShirtFolded!!
    }

@Suppress("ObjectPropertyName")
private var _ShirtFolded: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Dress: ImageVector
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
            ) {
                moveTo(212.86f, 210.49f)
                arcToRelative(1.08f, 1.08f, 0f, false, false, -0.08f, -0.19f)
                lineToRelative(-45.94f, -97.86f)
                lineToRelative(21.08f, -33.1f)
                lineToRelative(0.09f, -0.14f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -14.4f)
                curveToRelative(-0.07f, -0.12f, -0.15f, -0.24f, -0.23f, -0.36f)
                lineTo(166f, 33.33f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(33.12f)
                lineToRelative(-5.7f, 7.12f)
                arcToRelative(26f, 26f, 0f, false, true, -40.6f, 0f)
                lineTo(102f, 33.12f)
                verticalLineTo(8f)
                arcTo(6f, 6f, 0f, false, false, 90f, 8f)
                verticalLineTo(33.33f)
                lineTo(68.22f, 64.44f)
                curveToRelative(-0.08f, 0.12f, -0.16f, 0.24f, -0.23f, 0.36f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 14.4f)
                lineToRelative(0.09f, 0.14f)
                lineToRelative(21.08f, 33.1f)
                lineTo(43.22f, 210.3f)
                arcToRelative(1.08f, 1.08f, 0f, false, false, -0.08f, 0.19f)
                arcTo(14f, 14f, 0f, false, false, 56f, 230f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 12.87f, -19.51f)
                close()
                moveTo(78.26f, 73f)
                arcToRelative(2f, 2f, 0f, false, true, -0.05f, -1.89f)
                lineTo(96.32f, 45.23f)
                lineToRelative(2f, 2.51f)
                arcToRelative(38f, 38f, 0f, false, false, 59.34f, 0f)
                lineToRelative(2f, -2.51f)
                lineToRelative(18.11f, 25.86f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 1.89f)
                lineToRelative(-21f, 33f)
                horizontalLineTo(99.29f)
                close()
                moveTo(201.66f, 217.1f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, -1.67f, 0.9f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -1.87f, -2.72f)
                lineTo(99.81f, 118f)
                horizontalLineToRelative(56.38f)
                lineToRelative(45.67f, 97.28f)
                arcTo(1.92f, 1.92f, 0f, false, true, 201.66f, 217.1f)
                close()
            }
        }.build()
        return _Dress!!
    }

@Suppress("ObjectPropertyName")
private var _Dress: ImageVector? = null

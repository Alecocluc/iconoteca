package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Certificate: ImageVector
    get() {
        if (_Certificate != null) {
            return _Certificate!!
        }
        _Certificate = ImageVector.Builder(
            name = "Certificate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 128f)
                arcToRelative(54f, 54f, 0f, true, false, -92f, 38.32f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 8.68f, 5.37f)
                lineTo(192f, 214.71f)
                lineToRelative(29.32f, 14.66f)
                arcTo(6f, 6f, 0f, false, false, 224f, 230f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 3.15f, -0.9f)
                arcTo(6f, 6f, 0f, false, false, 230f, 224f)
                verticalLineTo(166.32f)
                arcTo(53.83f, 53.83f, 0f, false, false, 246f, 128f)
                close()
                moveToRelative(-96f, 0f)
                arcToRelative(42f, 42f, 0f, true, true, 42f, 42f)
                arcTo(42f, 42f, 0f, false, true, 150f, 128f)
                close()
                moveToRelative(68f, 86.29f)
                lineToRelative(-23.32f, -11.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(166f, 214.29f)
                verticalLineToRelative(-39f)
                arcToRelative(53.87f, 53.87f, 0f, false, false, 52f, 0f)
                close()
                moveTo(134f, 192f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(88f)
                arcTo(6f, 6f, 0f, false, true, 134f, 192f)
                close()
                moveToRelative(-16f, -56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 118f, 136f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 118f, 104f)
                close()
            }
        }.build()
        return _Certificate!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate: ImageVector? = null

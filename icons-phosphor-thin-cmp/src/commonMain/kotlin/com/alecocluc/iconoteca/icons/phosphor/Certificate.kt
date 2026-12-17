package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Certificate: ImageVector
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
                moveTo(244f, 128f)
                arcToRelative(52f, 52f, 0f, true, false, -88f, 37.47f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 5.79f, 3.58f)
                lineTo(192f, 212.47f)
                lineToRelative(30.21f, 15.11f)
                arcTo(4.05f, 4.05f, 0f, false, false, 224f, 228f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(165.47f)
                arcTo(51.85f, 51.85f, 0f, false, false, 244f, 128f)
                close()
                moveToRelative(-96f, 0f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 148f, 128f)
                close()
                moveToRelative(72f, 89.53f)
                lineToRelative(-26.21f, -13.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(164f, 217.53f)
                verticalLineTo(171.78f)
                arcToRelative(51.8f, 51.8f, 0f, false, false, 56f, 0f)
                close()
                moveTo(132f, 192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(88f)
                arcTo(4f, 4f, 0f, false, true, 132f, 192f)
                close()
                moveToRelative(-16f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 116f, 136f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 116f, 104f)
                close()
            }
        }.build()
        return _Certificate!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Certificate: ImageVector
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
                moveTo(232f, 88.86f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(152f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 11.58f, 7.16f)
                lineTo(192f, 216.94f)
                lineToRelative(28.42f, 14.22f)
                arcTo(8f, 8f, 0f, false, false, 232f, 224f)
                verticalLineTo(167.14f)
                arcToRelative(55.87f, 55.87f, 0f, false, false, 0f, -78.28f)
                close()
                moveTo(128f, 144f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(0f, -32f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(88f, 99.06f)
                lineToRelative(-20.42f, -10.22f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(168f, 211.06f)
                verticalLineTo(178.59f)
                arcToRelative(55.94f, 55.94f, 0f, false, false, 48f, 0f)
                close()
                moveTo(192f, 168f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 192f, 168f)
                close()
            }
        }.build()
        return _Certificate!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate: ImageVector? = null

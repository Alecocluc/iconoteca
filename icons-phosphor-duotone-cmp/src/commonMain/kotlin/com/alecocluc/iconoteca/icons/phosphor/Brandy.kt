package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Brandy: ImageVector
    get() {
        if (_Brandy != null) {
            return _Brandy!!
        }
        _Brandy = ImageVector.Builder(
            name = "Brandy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 88f)
                arcTo(88f, 88f, 0f, false, true, 40f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(95.63f, 95.63f, 0f, false, false, -15.53f, -52.37f)
                arcToRelative(8f, 8f, 0f, false, false, -6.7f, -3.63f)
                horizontalLineTo(54.23f)
                arcToRelative(8f, 8f, 0f, false, false, -6.7f, 3.63f)
                arcTo(95.63f, 95.63f, 0f, false, false, 32f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(96.12f, 96.12f, 0f, false, false, 88f, 95.66f)
                verticalLineTo(216f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(183.66f)
                arcTo(96.12f, 96.12f, 0f, false, false, 224f, 88f)
                close()
                moveTo(58.7f, 48f)
                horizontalLineTo(197.3f)
                arcToRelative(79.52f, 79.52f, 0f, false, true, 10.3f, 32f)
                horizontalLineTo(48.4f)
                arcTo(79.52f, 79.52f, 0f, false, true, 58.7f, 48f)
                close()
                moveTo(128f, 168f)
                arcTo(80.11f, 80.11f, 0f, false, true, 48.4f, 96f)
                horizontalLineTo(207.6f)
                arcTo(80.11f, 80.11f, 0f, false, true, 128f, 168f)
                close()
            }
        }.build()
        return _Brandy!!
    }

@Suppress("ObjectPropertyName")
private var _Brandy: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Television: ImageVector
    get() {
        if (_Television != null) {
            return _Television!!
        }
        _Television = ImageVector.Builder(
            name = "Television",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 72f)
                verticalLineTo(208f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 64f)
                horizontalLineTo(147.31f)
                lineToRelative(34.35f, -34.34f)
                arcToRelative(8f, 8f, 0f, true, false, -11.32f, -11.32f)
                lineTo(128f, 60.69f)
                lineTo(85.66f, 18.34f)
                arcTo(8f, 8f, 0f, false, false, 74.34f, 29.66f)
                lineTo(108.69f, 64f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 80f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 216f, 64f)
                close()
                moveTo(40f, 80f)
                horizontalLineTo(144f)
                verticalLineTo(200f)
                horizontalLineTo(40f)
                close()
                moveTo(216f, 200f)
                horizontalLineTo(160f)
                verticalLineTo(80f)
                horizontalLineToRelative(56f)
                verticalLineTo(200f)
                close()
                moveToRelative(-16f, -84f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 116f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 164f)
                close()
            }
        }.build()
        return _Television!!
    }

@Suppress("ObjectPropertyName")
private var _Television: ImageVector? = null

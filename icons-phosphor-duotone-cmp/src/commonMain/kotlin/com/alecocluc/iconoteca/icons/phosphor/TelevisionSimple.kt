package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TelevisionSimple: ImageVector
    get() {
        if (_TelevisionSimple != null) {
            return _TelevisionSimple!!
        }
        _TelevisionSimple = ImageVector.Builder(
            name = "TelevisionSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 80f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 80f)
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
                moveToRelative(0f, 136f)
                horizontalLineTo(40f)
                verticalLineTo(80f)
                horizontalLineTo(216f)
                verticalLineTo(200f)
                close()
            }
        }.build()
        return _TelevisionSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TelevisionSimple: ImageVector? = null

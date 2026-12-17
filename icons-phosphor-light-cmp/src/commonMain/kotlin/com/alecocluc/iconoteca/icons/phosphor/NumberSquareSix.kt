package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareSix: ImageVector
    get() {
        if (_NumberSquareSix != null) {
            return _NumberSquareSix!!
        }
        _NumberSquareSix = ImageVector.Builder(
            name = "NumberSquareSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(2f, 174f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-82f, -94f)
                arcToRelative(34.5f, 34.5f, 0f, false, false, -5.6f, 0.47f)
                lineToRelative(18.75f, -31.39f)
                arcToRelative(6f, 6f, 0f, false, false, -10.3f, -6.16f)
                lineToRelative(-32.24f, 54f)
                arcTo(34f, 34f, 0f, true, false, 128f, 114f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 128f, 170f)
                close()
            }
        }.build()
        return _NumberSquareSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareSix: ImageVector? = null

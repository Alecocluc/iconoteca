package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NewspaperClipping: ImageVector
    get() {
        if (_NewspaperClipping != null) {
            return _NewspaperClipping!!
        }
        _NewspaperClipping = ImageVector.Builder(
            name = "NewspaperClipping",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 8.68f, 5.37f)
                lineTo(64f, 206.71f)
                lineToRelative(29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineTo(128f, 206.71f)
                lineToRelative(29.32f, 14.66f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineTo(192f, 206.71f)
                lineToRelative(29.32f, 14.66f)
                arcTo(6f, 6f, 0f, false, false, 224f, 222f)
                arcToRelative(5.93f, 5.93f, 0f, false, false, 3.15f, -0.9f)
                arcTo(6f, 6f, 0f, false, false, 230f, 216f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 164.29f)
                lineToRelative(-23.32f, -11.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(160f, 209.29f)
                lineToRelative(-29.32f, -14.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(96f, 209.29f)
                lineTo(66.68f, 194.63f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(38f, 206.29f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(198f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 198f, 112f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 198f, 144f)
                close()
                moveTo(112f, 90f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 112f, 90f)
                close()
                moveToRelative(-6f, 64f)
                horizontalLineTo(70f)
                verticalLineTo(102f)
                horizontalLineToRelative(36f)
                close()
            }
        }.build()
        return _NewspaperClipping!!
    }

@Suppress("ObjectPropertyName")
private var _NewspaperClipping: ImageVector? = null

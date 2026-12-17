package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NewspaperClipping: ImageVector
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
                moveTo(72f, 104f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(48f)
                horizontalLineTo(72f)
                close()
                moveTo(232f, 56f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -11.58f, 7.15f)
                lineTo(192f, 208.94f)
                lineToRelative(-28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(128f, 208.94f)
                lineTo(99.58f, 223.15f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(64f, 208.94f)
                lineTo(35.58f, 223.15f)
                arcTo(8f, 8f, 0f, false, true, 24f, 216f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(120f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
                moveToRelative(80f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, false, 200f, 144f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, false, 200f, 112f)
                close()
            }
        }.build()
        return _NewspaperClipping!!
    }

@Suppress("ObjectPropertyName")
private var _NewspaperClipping: ImageVector? = null

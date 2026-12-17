package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Video: ImageVector
    get() {
        if (_Video != null) {
            return _Video!!
        }
        _Video = ImageVector.Builder(
            name = "Video",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveTo(112f, 144f)
                verticalLineTo(80f)
                lineToRelative(48f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.44f, 105.34f)
                lineToRelative(-48f, -32f)
                arcTo(8f, 8f, 0f, false, false, 104f, 80f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 12.44f, 6.66f)
                lineToRelative(48f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.32f)
                close()
                moveTo(120f, 129.05f)
                verticalLineTo(95f)
                lineToRelative(25.58f, 17f)
                close()
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                verticalLineTo(168f)
                close()
                moveToRelative(16f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
            }
        }.build()
        return _Video!!
    }

@Suppress("ObjectPropertyName")
private var _Video: ImageVector? = null

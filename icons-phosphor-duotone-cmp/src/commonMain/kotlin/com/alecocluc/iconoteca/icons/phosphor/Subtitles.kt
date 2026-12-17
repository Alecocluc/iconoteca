package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Subtitles: ImageVector
    get() {
        if (_Subtitles != null) {
            return _Subtitles!!
        }
        _Subtitles = ImageVector.Builder(
            name = "Subtitles",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 224f, 48f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                horizontalLineTo(224f)
                verticalLineTo(192f)
                close()
                moveTo(48f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(56f)
                arcTo(8f, 8f, 0f, false, true, 48f, 136f)
                close()
                moveToRelative(160f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 208f, 136f)
                close()
                moveToRelative(-48f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 160f, 168f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 208f, 168f)
                close()
            }
        }.build()
        return _Subtitles!!
    }

@Suppress("ObjectPropertyName")
private var _Subtitles: ImageVector? = null

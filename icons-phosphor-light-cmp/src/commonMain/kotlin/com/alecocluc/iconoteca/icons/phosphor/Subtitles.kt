package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Subtitles: ImageVector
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
            ) {
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 224f, 50f)
                close()
                moveToRelative(2f, 142f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(50f, 136f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(56f)
                arcTo(6f, 6f, 0f, false, true, 50f, 136f)
                close()
                moveToRelative(156f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(96f)
                arcTo(6f, 6f, 0f, false, true, 206f, 136f)
                close()
                moveToRelative(-48f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(96f)
                arcTo(6f, 6f, 0f, false, true, 158f, 168f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(16f)
                arcTo(6f, 6f, 0f, false, true, 206f, 168f)
                close()
            }
        }.build()
        return _Subtitles!!
    }

@Suppress("ObjectPropertyName")
private var _Subtitles: ImageVector? = null

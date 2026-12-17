package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Virus: ImageVector
    get() {
        if (_Virus != null) {
            return _Virus!!
        }
        _Virus = ImageVector.Builder(
            name = "Virus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 108f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 134f, 108f)
                close()
                moveToRelative(-26f, 14f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 108f, 122f)
                close()
                moveToRelative(82f, 6f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 190f, 128f)
                close()
                moveToRelative(-48f, 48f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 142f, 176f)
                close()
                moveToRelative(98f, -54f)
                horizontalLineTo(221.8f)
                arcToRelative(93.57f, 93.57f, 0f, false, false, -23.26f, -56.06f)
                lineToRelative(13.7f, -13.7f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-13.7f, 13.7f)
                arcTo(93.57f, 93.57f, 0f, false, false, 134f, 34.2f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(34.2f)
                arcTo(93.57f, 93.57f, 0f, false, false, 65.94f, 57.46f)
                lineToRelative(-13.7f, -13.7f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(13.7f, 13.7f)
                arcTo(93.57f, 93.57f, 0f, false, false, 34.2f, 122f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(34.2f)
                arcToRelative(93.57f, 93.57f, 0f, false, false, 23.26f, 56.06f)
                lineToRelative(-13.7f, 13.7f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(13.7f, -13.7f)
                arcTo(93.57f, 93.57f, 0f, false, false, 122f, 221.8f)
                verticalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(221.8f)
                arcToRelative(93.57f, 93.57f, 0f, false, false, 56.06f, -23.26f)
                lineToRelative(13.7f, 13.7f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineToRelative(-13.7f, -13.7f)
                arcTo(93.57f, 93.57f, 0f, false, false, 221.8f, 134f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(128f, 210f)
                arcToRelative(82f, 82f, 0f, true, true, 82f, -82f)
                arcTo(82.1f, 82.1f, 0f, false, true, 128f, 210f)
                close()
            }
        }.build()
        return _Virus!!
    }

@Suppress("ObjectPropertyName")
private var _Virus: ImageVector? = null

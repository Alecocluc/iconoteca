package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileVideo: ImageVector
    get() {
        if (_FileVideo != null) {
            return _FileVideo!!
        }
        _FileVideo = ImageVector.Builder(
            name = "FileVideo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(147.18f, 154.91f)
                arcToRelative(6f, 6f, 0f, false, false, -5.82f, -0.3f)
                lineToRelative(-23.5f, 11.51f)
                arcTo(14f, 14f, 0f, false, false, 104f, 154f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(56f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -12.92f)
                lineToRelative(23.26f, 12.23f)
                arcTo(6f, 6f, 0f, false, false, 150f, 216f)
                verticalLineTo(160f)
                arcTo(6f, 6f, 0f, false, false, 147.18f, 154.91f)
                close()
                moveTo(104f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(168f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(40f)
                arcTo(2f, 2f, 0f, false, true, 104f, 210f)
                close()
                moveToRelative(34f, -3.93f)
                lineToRelative(-20f, -10.52f)
                verticalLineTo(179.41f)
                lineToRelative(20f, -9.79f)
                close()
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
            }
        }.build()
        return _FileVideo!!
    }

@Suppress("ObjectPropertyName")
private var _FileVideo: ImageVector? = null

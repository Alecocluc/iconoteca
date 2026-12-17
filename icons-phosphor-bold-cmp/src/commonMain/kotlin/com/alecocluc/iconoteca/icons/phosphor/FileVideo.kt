package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileVideo: ImageVector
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
                moveTo(150.35f, 149.82f)
                arcToRelative(12f, 12f, 0f, false, false, -11.63f, -0.6f)
                lineTo(118f, 159.37f)
                arcTo(20f, 20f, 0f, false, false, 100f, 148f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(52f)
                arcToRelative(20f, 20f, 0f, false, false, 18.3f, -12f)
                lineToRelative(20.12f, 10.58f)
                arcTo(12f, 12f, 0f, false, false, 156f, 216f)
                verticalLineTo(160f)
                arcTo(12f, 12f, 0f, false, false, 150.35f, 149.82f)
                close()
                moveTo(96f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(172f)
                horizontalLineTo(96f)
                close()
                moveToRelative(36f, -7.87f)
                lineToRelative(-12f, -6.3f)
                verticalLineToRelative(-4.72f)
                lineToRelative(12f, -5.87f)
                close()
                moveTo(216.49f, 79.51f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineTo(212f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216.49f, 79.51f)
                close()
                moveTo(160f, 57f)
                lineToRelative(23f, 23f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FileVideo!!
    }

@Suppress("ObjectPropertyName")
private var _FileVideo: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileVideo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(112f, 175.67f)
                lineTo(144f, 160f)
                verticalLineToRelative(56f)
                lineToRelative(-32f, -16.82f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveTo(152f, 32f)
                verticalLineTo(88f)
                horizontalLineToRelative(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148.23f, 153.21f)
                arcToRelative(8f, 8f, 0f, false, false, -7.75f, -0.39f)
                lineToRelative(-21.22f, 10.39f)
                arcTo(16f, 16f, 0f, false, false, 104f, 152f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, false, 15.44f, -11.87f)
                lineToRelative(20.84f, 11f)
                arcTo(8f, 8f, 0f, false, false, 152f, 216f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 148.23f, 153.21f)
                close()
                moveTo(104f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(168f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(31f)
                curveToRelative(0f, 0.13f, 0f, 0.25f, 0f, 0.38f)
                verticalLineTo(208f)
                close()
                moveToRelative(32f, -5.24f)
                lineToRelative(-16f, -8.42f)
                verticalLineTo(180.66f)
                lineToRelative(16f, -7.83f)
                close()
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineTo(216f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FileVideo!!
    }

@Suppress("ObjectPropertyName")
private var _FileVideo: ImageVector? = null

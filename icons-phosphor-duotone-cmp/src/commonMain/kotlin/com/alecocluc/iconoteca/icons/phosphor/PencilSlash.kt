package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PencilSlash: ImageVector
    get() {
        if (_PencilSlash != null) {
            return _PencilSlash!!
        }
        _PencilSlash = ImageVector.Builder(
            name = "PencilSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(221.66f, 90.34f)
                lineTo(192f, 120f)
                lineTo(136f, 64f)
                lineToRelative(29.66f, -29.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 0f)
                lineTo(221.66f, 79f)
                arcTo(8f, 8f, 0f, false, true, 221.66f, 90.34f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineToRelative(48.2f, 53f)
                lineTo(36.68f, 152f)
                arcTo(15.89f, 15.89f, 0f, false, false, 32f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(92.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 104f, 219.31f)
                lineToRelative(50.4f, -50.39f)
                lineToRelative(47.69f, 52.46f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveToRelative(63f, 93.12f)
                lineTo(68f, 176.69f)
                lineTo(51.31f, 160f)
                lineToRelative(49.75f, -49.74f)
                close()
                moveTo(48f, 179.31f)
                lineTo(76.69f, 208f)
                horizontalLineTo(48f)
                close()
                moveToRelative(48f, 25.38f)
                lineTo(79.32f, 188f)
                lineToRelative(48.41f, -48.41f)
                lineToRelative(15.89f, 17.48f)
                close()
                moveTo(227.32f, 73.37f)
                lineTo(182.63f, 28.69f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineTo(118.33f, 70.36f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.31f)
                lineTo(136f, 75.31f)
                lineTo(152.69f, 92f)
                lineTo(145f, 99.69f)
                arcTo(8f, 8f, 0f, true, false, 156.31f, 111f)
                lineToRelative(7.69f, -7.69f)
                lineTo(180.69f, 120f)
                lineToRelative(-9f, 9f)
                arcTo(8f, 8f, 0f, false, false, 183f, 140.34f)
                lineTo(227.32f, 96f)
                arcTo(16f, 16f, 0f, false, false, 227.32f, 73.37f)
                close()
                moveTo(192f, 108.69f)
                lineTo(147.32f, 64f)
                lineToRelative(24f, -24f)
                lineTo(216f, 84.69f)
                close()
            }
        }.build()
        return _PencilSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSlash: ImageVector? = null

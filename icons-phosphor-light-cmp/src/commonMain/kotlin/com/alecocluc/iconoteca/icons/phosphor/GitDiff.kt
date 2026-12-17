package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitDiff: ImageVector
    get() {
        if (_GitDiff != null) {
            return _GitDiff!!
        }
        _GitDiff = ImageVector.Builder(
            name = "GitDiff",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 154f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(33.52f)
                lineToRelative(-31.7f, -31.7f)
                arcTo(41.75f, 41.75f, 0f, false, true, 62f, 132.12f)
                verticalLineTo(93.4f)
                arcToRelative(30f, 30f, 0f, true, false, -12f, 0f)
                verticalLineToRelative(38.72f)
                arcTo(53.65f, 53.65f, 0f, false, false, 65.82f, 170.3f)
                lineTo(97.52f, 202f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(160f)
                arcTo(6f, 6f, 0f, false, false, 112f, 154f)
                close()
                moveTo(38f, 64f)
                arcTo(18f, 18f, 0f, true, true, 56f, 82f)
                arcTo(18f, 18f, 0f, false, true, 38f, 64f)
                close()
                moveToRelative(168f, 98.6f)
                verticalLineTo(123.88f)
                arcTo(53.65f, 53.65f, 0f, false, false, 190.18f, 85.7f)
                lineTo(158.48f, 54f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(62.48f)
                lineToRelative(31.7f, 31.7f)
                arcToRelative(41.75f, 41.75f, 0f, false, true, 12.3f, 29.7f)
                verticalLineTo(162.6f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                close()
                moveTo(200f, 210f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 200f, 210f)
                close()
            }
        }.build()
        return _GitDiff!!
    }

@Suppress("ObjectPropertyName")
private var _GitDiff: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GitDiff: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 64f)
                arcTo(24f, 24f, 0f, true, true, 56f, 40f)
                arcTo(24f, 24f, 0f, false, true, 80f, 64f)
                close()
                moveTo(200f, 168f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 200f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(28.69f)
                lineTo(75.72f, 160.4f)
                arcTo(39.71f, 39.71f, 0f, false, true, 64f, 132.12f)
                verticalLineTo(95f)
                arcToRelative(32f, 32f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(37.13f)
                arcToRelative(55.67f, 55.67f, 0f, false, false, 16.4f, 39.6f)
                lineTo(92.69f, 200f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 112f, 152f)
                close()
                moveTo(40f, 64f)
                arcTo(16f, 16f, 0f, true, true, 56f, 80f)
                arcTo(16f, 16f, 0f, false, true, 40f, 64f)
                close()
                moveToRelative(168f, 97f)
                verticalLineTo(123.88f)
                arcToRelative(55.67f, 55.67f, 0f, false, false, -16.4f, -39.6f)
                lineTo(163.31f, 56f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(67.31f)
                lineTo(180.28f, 95.6f)
                arcTo(39.71f, 39.71f, 0f, false, true, 192f, 123.88f)
                verticalLineTo(161f)
                arcToRelative(32f, 32f, 0f, true, false, 16f, 0f)
                close()
                moveToRelative(-8f, 47f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 208f)
                close()
            }
        }.build()
        return _GitDiff!!
    }

@Suppress("ObjectPropertyName")
private var _GitDiff: ImageVector? = null

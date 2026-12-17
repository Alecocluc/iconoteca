package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GitDiff: ImageVector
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
                moveTo(120f, 160f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(92.69f)
                lineTo(64.4f, 171.72f)
                arcTo(55.67f, 55.67f, 0f, false, true, 48f, 132.12f)
                verticalLineTo(95f)
                arcToRelative(32f, 32f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(37.13f)
                arcTo(39.71f, 39.71f, 0f, false, false, 75.72f, 160.4f)
                lineTo(104f, 188.69f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(88f, 1f)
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
            }
        }.build()
        return _GitDiff!!
    }

@Suppress("ObjectPropertyName")
private var _GitDiff: ImageVector? = null

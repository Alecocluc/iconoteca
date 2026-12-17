package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DotsSix: ImageVector
    get() {
        if (_DotsSix != null) {
            return _DotsSix!!
        }
        _DotsSix = ImageVector.Builder(
            name = "DotsSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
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
                moveTo(68f, 168f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 68f, 168f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 68f, 112f)
                close()
                moveToRelative(60f, 56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 168f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 112f)
                close()
                moveToRelative(60f, 56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 168f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 112f)
                close()
            }
        }.build()
        return _DotsSix!!
    }

@Suppress("ObjectPropertyName")
private var _DotsSix: ImageVector? = null

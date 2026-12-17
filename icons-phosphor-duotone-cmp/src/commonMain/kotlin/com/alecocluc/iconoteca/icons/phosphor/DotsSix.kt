package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DotsSix: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 32f, 48f)
                horizontalLineTo(224f)
                arcTo(16f, 16f, 0f, false, true, 240f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 92f)
                arcTo(12f, 12f, 0f, true, true, 60f, 80f)
                arcTo(12f, 12f, 0f, false, true, 72f, 92f)
                close()
                moveToRelative(56f, -12f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(68f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 104f)
                close()
                moveTo(60f, 152f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 60f, 152f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 152f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 196f, 152f)
                close()
            }
        }.build()
        return _DotsSix!!
    }

@Suppress("ObjectPropertyName")
private var _DotsSix: ImageVector? = null

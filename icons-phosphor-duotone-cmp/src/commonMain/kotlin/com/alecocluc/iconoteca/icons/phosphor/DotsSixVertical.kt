package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DotsSixVertical: ImageVector
    get() {
        if (_DotsSixVertical != null) {
            return _DotsSixVertical!!
        }
        _DotsSixVertical = ImageVector.Builder(
            name = "DotsSixVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 32f)
                verticalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(32f)
                arcTo(16f, 16f, 0f, false, true, 64f, 16f)
                horizontalLineTo(192f)
                arcTo(16f, 16f, 0f, false, true, 208f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 60f)
                arcTo(12f, 12f, 0f, true, true, 92f, 48f)
                arcTo(12f, 12f, 0f, false, true, 104f, 60f)
                close()
                moveToRelative(60f, 12f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 72f)
                close()
                moveTo(92f, 116f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 92f, 116f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 116f)
                close()
                moveTo(92f, 184f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 92f, 184f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 184f)
                close()
            }
        }.build()
        return _DotsSixVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsSixVertical: ImageVector? = null

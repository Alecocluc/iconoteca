package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DotsThreeVertical: ImageVector
    get() {
        if (_DotsThreeVertical != null) {
            return _DotsThreeVertical!!
        }
        _DotsThreeVertical = ImageVector.Builder(
            name = "DotsThreeVertical",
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
                moveTo(140f, 128f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 128f)
                close()
                moveTo(128f, 72f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 72f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 184f)
                close()
            }
        }.build()
        return _DotsThreeVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsThreeVertical: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LinkedinLogo: ImageVector
    get() {
        if (_LinkedinLogo != null) {
            return _LinkedinLogo!!
        }
        _LinkedinLogo = ImageVector.Builder(
            name = "LinkedinLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 24f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 216f, 24f)
                close()
                moveToRelative(0f, 192f)
                horizontalLineTo(40f)
                verticalLineTo(40f)
                horizontalLineTo(216f)
                verticalLineTo(216f)
                close()
                moveTo(96f, 112f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(88f, 28f)
                verticalLineToRelative(36f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(140f)
                arcToRelative(20f, 20f, 0f, false, false, -40f, 0f)
                verticalLineToRelative(36f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 15.79f, -1.78f)
                arcTo(36f, 36f, 0f, false, true, 184f, 140f)
                close()
                moveTo(100f, 84f)
                arcTo(12f, 12f, 0f, true, true, 88f, 72f)
                arcTo(12f, 12f, 0f, false, true, 100f, 84f)
                close()
            }
        }.build()
        return _LinkedinLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedinLogo: ImageVector? = null

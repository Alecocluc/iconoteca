package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Desktop: ImageVector
    get() {
        if (_Desktop != null) {
            return _Desktop!!
        }
        _Desktop = ImageVector.Builder(
            name = "Desktop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 64f)
                verticalLineToRelative(88f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 48f, 48f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 24f, 64f)
                verticalLineTo(176f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(200f)
                horizontalLineToRelative(72f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, false, 208f, 40f)
                close()
                moveTo(48f, 56f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(80f)
                horizontalLineTo(40f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, true, 48f, 56f)
                close()
                moveTo(208f, 184f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                horizontalLineTo(216f)
                verticalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 208f, 184f)
                close()
            }
        }.build()
        return _Desktop!!
    }

@Suppress("ObjectPropertyName")
private var _Desktop: ImageVector? = null

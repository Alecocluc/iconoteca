package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Rainbow: ImageVector
    get() {
        if (_Rainbow != null) {
            return _Rainbow!!
        }
        _Rainbow = ImageVector.Builder(
            name = "Rainbow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 168f)
                verticalLineToRelative(16f)
                horizontalLineTo(176f)
                verticalLineTo(168f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(16f)
                verticalLineTo(168f)
                arcToRelative(112f, 112f, 0f, false, true, 224f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 168f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(168f)
                arcToRelative(40f, 40f, 0f, false, false, -80f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(168f)
                arcToRelative(56f, 56f, 0f, false, true, 112f, 0f)
                close()
                moveTo(128f, 80f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(168f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(168f)
                arcTo(88.1f, 88.1f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, -32f)
                arcTo(120.13f, 120.13f, 0f, false, false, 8f, 168f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(168f)
                arcToRelative(104f, 104f, 0f, false, true, 208f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(168f)
                arcTo(120.13f, 120.13f, 0f, false, false, 128f, 48f)
                close()
            }
        }.build()
        return _Rainbow!!
    }

@Suppress("ObjectPropertyName")
private var _Rainbow: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChalkboardSimple: ImageVector
    get() {
        if (_ChalkboardSimple != null) {
            return _ChalkboardSimple!!
        }
        _ChalkboardSimple = ImageVector.Builder(
            name = "ChalkboardSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 168f)
                verticalLineToRelative(32f)
                horizontalLineTo(120f)
                verticalLineTo(168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 168f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(224f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(96f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 248f, 200f)
                close()
                moveToRelative(-120f, -8f)
                horizontalLineToRelative(48f)
                verticalLineTo(176f)
                horizontalLineTo(128f)
                close()
            }
        }.build()
        return _ChalkboardSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardSimple: ImageVector? = null

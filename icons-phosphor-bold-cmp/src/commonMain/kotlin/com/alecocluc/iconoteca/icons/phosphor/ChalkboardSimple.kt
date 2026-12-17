package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChalkboardSimple: ImageVector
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
            ) {
                moveTo(20f, 160f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(44f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(232f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(92f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(44f)
                arcTo(12f, 12f, 0f, false, true, 252f, 200f)
                close()
                moveTo(132f, 188f)
                horizontalLineToRelative(40f)
                verticalLineTo(172f)
                horizontalLineTo(132f)
                close()
            }
        }.build()
        return _ChalkboardSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardSimple: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SelectionForeground: ImageVector
    get() {
        if (_SelectionForeground != null) {
            return _SelectionForeground!!
        }
        _SelectionForeground = ImageVector.Builder(
            name = "SelectionForeground",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, true, 68f, 216f)
                close()
                moveToRelative(44f, -12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(40f, 172f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(16f)
                arcTo(12f, 12f, 0f, false, false, 40f, 172f)
                close()
                moveToRelative(128f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-8f)
                arcTo(12f, 12f, 0f, false, false, 168f, 188f)
                close()
                moveToRelative(0f, -72f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, false, 168f, 116f)
                close()
                moveTo(56f, 76f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 96f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(208f, 28f)
                horizontalLineTo(100f)
                arcTo(20f, 20f, 0f, false, false, 80f, 48f)
                verticalLineTo(88f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, 0f, 0.6f)
                arcTo(12f, 12f, 0f, false, false, 92f, 100f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineToRelative(-8f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                verticalLineTo(152f)
                horizontalLineTo(180f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
            }
        }.build()
        return _SelectionForeground!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionForeground: ImageVector? = null

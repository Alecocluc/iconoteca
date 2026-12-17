package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SelectionBackground: ImageVector
    get() {
        if (_SelectionBackground != null) {
            return _SelectionBackground!!
        }
        _SelectionBackground = ImageVector.Builder(
            name = "SelectionBackground",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 80f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(100f)
                arcTo(20f, 20f, 0f, false, false, 156f, 80f)
                close()
                moveToRelative(-4f, 124f)
                horizontalLineTo(52f)
                verticalLineTo(104f)
                horizontalLineTo(152f)
                close()
                moveTo(132f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(144f)
                arcTo(12f, 12f, 0f, false, true, 132f, 40f)
                close()
                moveToRelative(96f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(52f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(8f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveToRelative(0f, 48f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(0f, 56f)
                verticalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(76f, 56f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 96f, 28f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _SelectionBackground!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionBackground: ImageVector? = null

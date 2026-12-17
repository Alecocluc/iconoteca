package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SelectionBackground: ImageVector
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
                moveTo(160f, 82f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 96f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(160f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(96f)
                arcTo(14f, 14f, 0f, false, false, 160f, 82f)
                close()
                moveToRelative(2f, 126f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(160f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(138f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(144f)
                arcTo(6f, 6f, 0f, false, true, 138f, 40f)
                close()
                moveToRelative(84f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(8f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveToRelative(0f, 48f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(0f, 56f)
                verticalLineToRelative(8f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(82f, 56f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 96f, 34f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
            }
        }.build()
        return _SelectionBackground!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionBackground: ImageVector? = null

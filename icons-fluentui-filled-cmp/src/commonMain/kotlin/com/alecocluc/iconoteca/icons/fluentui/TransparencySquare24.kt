package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TransparencySquare24: ImageVector
    get() {
        if (_TransparencySquare24 != null) {
            return _TransparencySquare24!!
        }
        _TransparencySquare24 = ImageVector.Builder(
            name = "TransparencySquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 2.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2.5f, 6.25f)
                verticalLineToRelative(11.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(11.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(6.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineTo(4.5f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(0f, 5.75f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(4f)
                horizontalLineTo(16f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(16f)
                verticalLineTo(16f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(8f)
                verticalLineTo(16f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(7.5f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(0f, 0f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _TransparencySquare24!!
    }

@Suppress("ObjectPropertyName")
private var _TransparencySquare24: ImageVector? = null

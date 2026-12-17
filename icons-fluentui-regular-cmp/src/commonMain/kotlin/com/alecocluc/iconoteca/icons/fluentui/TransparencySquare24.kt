package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TransparencySquare24: ImageVector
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
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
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
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 0f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _TransparencySquare24!!
    }

@Suppress("ObjectPropertyName")
private var _TransparencySquare24: ImageVector? = null

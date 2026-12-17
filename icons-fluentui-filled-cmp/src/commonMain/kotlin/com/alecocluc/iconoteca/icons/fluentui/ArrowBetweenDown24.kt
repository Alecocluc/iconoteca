package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowBetweenDown24: ImageVector
    get() {
        if (_ArrowBetweenDown24 != null) {
            return _ArrowBetweenDown24!!
        }
        _ArrowBetweenDown24 = ImageVector.Builder(
            name = "ArrowBetweenDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2.25f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(0.25f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7f, 5f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-0.25f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-0.25f)
                close()
                moveToRelative(5.5f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7.09f)
                lineToRelative(2.8f, -2.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineToRelative(2.8f, 2.8f)
                verticalLineTo(7.25f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(4.5f, 21.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 19f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(0.25f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.25f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-0.25f)
                close()
            }
        }.build()
        return _ArrowBetweenDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBetweenDown24: ImageVector? = null

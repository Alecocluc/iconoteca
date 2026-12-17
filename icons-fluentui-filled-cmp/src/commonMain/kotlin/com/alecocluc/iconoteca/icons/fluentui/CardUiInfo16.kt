package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CardUiInfo16: ImageVector
    get() {
        if (_CardUiInfo16 != null) {
            return _CardUiInfo16!!
        }
        _CardUiInfo16 = ImageVector.Builder(
            name = "CardUiInfo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-2f, -9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 3.5f)
                verticalLineToRelative(1.52f)
                arcTo(5.5f, 5.5f, 0f, false, false, 5.02f, 11f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 8.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(2f, 7f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.24f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
                moveToRelative(-7f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _CardUiInfo16!!
    }

@Suppress("ObjectPropertyName")
private var _CardUiInfo16: ImageVector? = null

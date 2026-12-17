package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stream48: ImageVector
    get() {
        if (_Stream48 != null) {
            return _Stream48!!
        }
        _Stream48 = ImageVector.Builder(
            name = "Stream48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30.5f, 7f)
                curveTo(23.6f, 7f, 18f, 12.6f, 18f, 19.5f)
                verticalLineToRelative(1f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, 7.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-1f)
                arcTo(15.5f, 15.5f, 0f, false, true, 30.5f, 4f)
                horizontalLineToRelative(4.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(30.5f)
                close()
                moveToRelative(2f, 8f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -6.5f, 6.5f)
                verticalLineToRelative(1f)
                arcTo(13.5f, 13.5f, 0f, false, true, 12.5f, 36f)
                horizontalLineToRelative(-7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(7f)
                curveTo(18.3f, 33f, 23f, 28.3f, 23f, 22.5f)
                verticalLineToRelative(-1f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 9.5f, -9.5f)
                horizontalLineToRelative(10f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-10f)
                close()
                moveToRelative(1.5f, 9.36f)
                curveToRelative(0f, -0.75f, 0.61f, -1.36f, 1.36f, -1.36f)
                horizontalLineToRelative(7.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7.14f)
                arcTo(4.36f, 4.36f, 0f, false, false, 31f, 24.36f)
                curveTo(31f, 33.56f, 23.55f, 41f, 14.36f, 41f)
                horizontalLineToRelative(-0.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(0.86f)
                curveTo(25.21f, 44f, 34f, 35.2f, 34f, 24.36f)
                close()
            }
        }.build()
        return _Stream48!!
    }

@Suppress("ObjectPropertyName")
private var _Stream48: ImageVector? = null

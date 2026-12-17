package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionBehind20: ImageVector
    get() {
        if (_TextPositionBehind20 != null) {
            return _TextPositionBehind20!!
        }
        _TextPositionBehind20 = ImageVector.Builder(
            name = "TextPositionBehind20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(5f, 5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, -7.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(8.75f, 1.75f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(-13f, -1.5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(5.25f, -6f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _TextPositionBehind20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionBehind20: ImageVector? = null

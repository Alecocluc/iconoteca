package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TextDensity32: ImageVector
    get() {
        if (_TextDensity32 != null) {
            return _TextDensity32!!
        }
        _TextDensity32 = ImageVector.Builder(
            name = "TextDensity32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-27f)
                close()
                moveTo(18.5f, 8f)
                horizontalLineTo(26f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(26f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(1f)
                close()
                moveTo(26f, 19f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-1f)
                horizontalLineTo(26f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-1f)
                horizontalLineTo(26f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                close()
                moveTo(3.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                verticalLineTo(5f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(3f, 25.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(3f, 15.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-11f)
                close()
            }
        }.build()
        return _TextDensity32!!
    }

@Suppress("ObjectPropertyName")
private var _TextDensity32: ImageVector? = null

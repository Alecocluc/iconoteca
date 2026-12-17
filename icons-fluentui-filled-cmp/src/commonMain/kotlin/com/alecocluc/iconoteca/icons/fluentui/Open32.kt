package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Open32: ImageVector
    get() {
        if (_Open32 != null) {
            return _Open32!!
        }
        _Open32 = ImageVector.Builder(
            name = "Open32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 5.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(16.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 24.25f, 29f)
                horizontalLineTo(7.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 3f, 24.25f)
                verticalLineTo(7.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 7.75f, 3f)
                horizontalLineToRelative(5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(18f, 4.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.27f)
                lineToRelative(-6.37f, 6.36f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.76f)
                lineToRelative(6.36f, -6.37f)
                horizontalLineToRelative(-5.48f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _Open32!!
    }

@Suppress("ObjectPropertyName")
private var _Open32: ImageVector? = null

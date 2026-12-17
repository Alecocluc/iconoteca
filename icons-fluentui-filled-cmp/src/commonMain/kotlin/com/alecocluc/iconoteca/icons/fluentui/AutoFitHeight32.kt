package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AutoFitHeight32: ImageVector
    get() {
        if (_AutoFitHeight32 != null) {
            return _AutoFitHeight32!!
        }
        _AutoFitHeight32 = ImageVector.Builder(
            name = "AutoFitHeight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.88f, 26.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(17.63f)
                close()
                moveTo(15.2f, 7.29f)
                curveToRelative(0.5f, -0.4f, 1.22f, -0.37f, 1.67f, 0.09f)
                lineToRelative(3.75f, 3.75f)
                lineToRelative(0.09f, 0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.75f)
                lineToRelative(-0.1f, -0.09f)
                lineToRelative(-1.61f, -1.61f)
                verticalLineToRelative(9.46f)
                lineToRelative(1.62f, -1.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-3.75f, 3.75f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-3.75f, -3.75f)
                lineToRelative(-0.09f, -0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.75f)
                lineToRelative(0.1f, 0.09f)
                lineToRelative(1.61f, 1.61f)
                verticalLineToRelative(-9.46f)
                lineToRelative(-1.62f, 1.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(3.75f, -3.75f)
                lineToRelative(0.1f, -0.09f)
                close()
                moveToRelative(9.67f, -4.27f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.48f)
                lineToRelative(-0.13f, 0.01f)
                horizontalLineTo(7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(17.63f)
                close()
            }
        }.build()
        return _AutoFitHeight32!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitHeight32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Home32: ImageVector
    get() {
        if (_Home32 != null) {
            return _Home32!!
        }
        _Home32 = ImageVector.Builder(
            name = "Home32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.9f, 2.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.2f, 0f)
                lineToRelative(9.75f, 8.28f)
                arcTo(3.25f, 3.25f, 0f, false, true, 29f, 13.54f)
                verticalLineTo(26.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 29f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 26.5f)
                verticalLineTo(13.54f)
                curveToRelative(0f, -0.95f, 0.42f, -1.86f, 1.15f, -2.48f)
                lineToRelative(9.75f, -8.28f)
                close()
            }
        }.build()
        return _Home32!!
    }

@Suppress("ObjectPropertyName")
private var _Home32: ImageVector? = null

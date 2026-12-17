package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Home32: ImageVector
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
                moveTo(16.81f, 4.3f)
                curveToRelative(-0.47f, -0.4f, -1.15f, -0.4f, -1.62f, 0f)
                lineTo(5.44f, 12.6f)
                curveToRelative(-0.28f, 0.24f, -0.44f, 0.58f, -0.44f, 0.95f)
                verticalLineTo(26.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.28f, 0.23f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(13.54f)
                curveToRelative(0f, -0.37f, -0.16f, -0.71f, -0.44f, -0.95f)
                lineTo(16.81f, 4.3f)
                close()
                moveTo(13.9f, 2.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.2f, 0f)
                lineToRelative(9.75f, 8.28f)
                arcTo(3.25f, 3.25f, 0f, false, true, 29f, 13.54f)
                verticalLineTo(26.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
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

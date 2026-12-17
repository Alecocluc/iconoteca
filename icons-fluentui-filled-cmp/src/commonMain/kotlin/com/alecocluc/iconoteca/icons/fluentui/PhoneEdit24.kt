package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneEdit24: ImageVector
    get() {
        if (_PhoneEdit24 != null) {
            return _PhoneEdit24!!
        }
        _PhoneEdit24 = ImageVector.Builder(
            name = "PhoneEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.2f, 7.57f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, true, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.34f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-0.8f, 0.2f, -1.52f, -0.52f, -1.32f, -1.32f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                close()
                moveToRelative(-0.71f, -0.7f)
                lineToRelative(4.5f, -4.5f)
                arcTo(2.24f, 2.24f, 0f, false, false, 15.75f, 2f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 2f, 6f, 3f, 6f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(6f, 20.99f, 7f, 22f, 8.25f, 22f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-9.1f)
                lineToRelative(-0.86f, 0.86f)
                curveToRelative(-0.48f, 0.47f, -1.07f, 0.8f, -1.72f, 0.97f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-1.52f, 0.38f, -2.9f, -1f, -2.53f, -2.53f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.16f, -0.65f, 0.5f, -1.24f, 0.97f, -1.72f)
                close()
                moveTo(13.25f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _PhoneEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEdit24: ImageVector? = null

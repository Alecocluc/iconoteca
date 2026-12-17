package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneEdit24: ImageVector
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
                moveTo(15.75f, 2f)
                curveToRelative(0.46f, 0f, 0.88f, 0.14f, 1.24f, 0.37f)
                lineTo(15.85f, 3.5f)
                lineToRelative(-0.1f, -0.01f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-7.73f)
                curveToRelative(0.23f, -0.14f, 0.44f, -0.31f, 0.64f, -0.5f)
                lineToRelative(0.86f, -0.87f)
                verticalLineToRelative(9.1f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 22f, 6f, 21f, 6f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(6f, 3.01f, 7f, 2f, 8.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-2.5f, 15.5f)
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

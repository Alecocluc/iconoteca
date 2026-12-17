package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Phone32: ImageVector
    get() {
        if (_Phone32 != null) {
            return _Phone32!!
        }
        _Phone32 = ImageVector.Builder(
            name = "Phone32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(10.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 7f, 5.25f)
                verticalLineToRelative(21.5f)
                curveTo(7f, 28.55f, 8.46f, 30f, 10.25f, 30f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(25f, 3.45f, 23.54f, 2f, 21.75f, 2f)
                horizontalLineToRelative(-11.5f)
                close()
                moveTo(8f, 5.25f)
                curveTo(8f, 4.01f, 9f, 3f, 10.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(22.99f, 3f, 24f, 4f, 24f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-11.5f)
                curveTo(9.01f, 29f, 8f, 28f, 8f, 26.75f)
                verticalLineTo(5.25f)
                close()
            }
        }.build()
        return _Phone32!!
    }

@Suppress("ObjectPropertyName")
private var _Phone32: ImageVector? = null

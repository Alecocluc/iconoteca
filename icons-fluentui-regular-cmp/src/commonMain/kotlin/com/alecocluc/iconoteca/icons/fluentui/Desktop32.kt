package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Desktop32: ImageVector
    get() {
        if (_Desktop32 != null) {
            return _Desktop32!!
        }
        _Desktop32 = ImageVector.Builder(
            name = "Desktop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(15.5f)
                curveTo(2f, 23.55f, 3.46f, 25f, 5.25f, 25f)
                horizontalLineToRelative(6.76f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6.74f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(30f, 4.45f, 28.54f, 3f, 26.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(12.76f, 22f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                close()
                moveTo(4f, 6.25f)
                curveTo(4f, 5.56f, 4.56f, 5f, 5.25f, 5f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 23f, 4f, 22.44f, 4f, 21.75f)
                verticalLineTo(6.25f)
                close()
            }
        }.build()
        return _Desktop32!!
    }

@Suppress("ObjectPropertyName")
private var _Desktop32: ImageVector? = null

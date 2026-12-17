package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InprivateAccount16: ImageVector
    get() {
        if (_InprivateAccount16 != null) {
            return _InprivateAccount16!!
        }
        _InprivateAccount16 = ImageVector.Builder(
            name = "InprivateAccount16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4.96f)
                curveToRelative(-0.05f, 0.34f, -0.16f, 0.68f, -0.32f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.93f)
                curveToRelative(-0.86f, 0.88f, -2.2f, 1.5f, -3.93f, 1.5f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-0.8f, -4.25f)
                arcToRelative(2.77f, 2.77f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.3f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, -3f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.7f)
                close()
            }
        }.build()
        return _InprivateAccount16!!
    }

@Suppress("ObjectPropertyName")
private var _InprivateAccount16: ImageVector? = null

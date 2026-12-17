package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.InprivateAccount16: ImageVector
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
                moveTo(13f, 9.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 8f, 3f, 8.67f, 3f, 9.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(1.73f, 0f, 3.07f, -0.62f, 3.93f, -1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(0.5f)
                curveToRelative(-2.57f, 0f, -4f, -1.56f, -4f, -3f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-0.36f, 2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4.96f)
                curveToRelative(-0.05f, 0.34f, -0.16f, 0.68f, -0.32f, 1f)
                close()
                moveToRelative(-1.89f, -7.25f)
                curveToRelative(0f, -0.17f, -0.02f, -0.34f, -0.05f, -0.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.7f)
                curveToRelative(0.03f, -0.16f, 0.05f, -0.33f, 0.05f, -0.5f)
                close()
                moveTo(8f, 1.5f)
                curveToRelative(0.97f, 0f, 1.81f, 0.5f, 2.3f, 1.25f)
                horizontalLineTo(8f)
                verticalLineTo(2.5f)
                arcTo(1.75f, 1.75f, 0f, true, false, 8f, 6f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(2.3f)
                arcTo(2.75f, 2.75f, 0f, true, true, 8f, 1.5f)
                close()
            }
        }.build()
        return _InprivateAccount16!!
    }

@Suppress("ObjectPropertyName")
private var _InprivateAccount16: ImageVector? = null

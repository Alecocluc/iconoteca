package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Money16: ImageVector
    get() {
        if (_Money16 != null) {
            return _Money16!!
        }
        _Money16 = ImageVector.Builder(
            name = "Money16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4.25f)
                curveTo(1f, 3.56f, 1.56f, 3f, 2.25f, 3f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-9.5f)
                curveTo(1.56f, 11f, 1f, 10.44f, 1f, 9.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(3f, 0.25f)
                verticalLineTo(4f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveTo(3.33f, 6f, 4f, 5.33f, 4f, 4.5f)
                close()
                moveTo(9f, 7f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
                moveToRelative(2f, -3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4f)
                close()
                moveTo(4f, 9.5f)
                curveTo(4f, 8.67f, 3.33f, 8f, 2.5f, 8f)
                horizontalLineTo(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(7f, 0.5f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-6.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.43f, -1.04f)
                curveToRelative(0.14f, 0.03f, 0.28f, 0.04f, 0.43f, 0.04f)
                horizontalLineToRelative(8.25f)
                curveTo(12.99f, 12f, 14f, 11f, 14f, 9.75f)
                verticalLineTo(5.09f)
                curveToRelative(0.58f, 0.2f, 1f, 0.76f, 1f, 1.41f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(4.5f)
                close()
            }
        }.build()
        return _Money16!!
    }

@Suppress("ObjectPropertyName")
private var _Money16: ImageVector? = null

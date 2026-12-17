package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAlert16: ImageVector
    get() {
        if (_PersonAlert16 != null) {
            return _PersonAlert16!!
        }
        _PersonAlert16 = ImageVector.Builder(
            name = "PersonAlert16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.53f, 12.36f)
                curveToRelative(-0.5f, 0.43f, -0.63f, 1.05f, -0.46f, 1.58f)
                curveTo(3.5f, 13.58f, 2f, 11.77f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(4.53f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.53f, 2f)
                verticalLineToRelative(1.54f)
                lineToRelative(-0.97f, 0.82f)
                close()
                moveTo(7f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveTo(8.5f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.88f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(8.5f, 12f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
            }
        }.build()
        return _PersonAlert16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlert16: ImageVector? = null

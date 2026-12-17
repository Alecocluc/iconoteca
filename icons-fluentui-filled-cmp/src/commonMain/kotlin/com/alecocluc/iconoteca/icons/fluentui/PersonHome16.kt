package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonHome16: ImageVector
    get() {
        if (_PersonHome16 != null) {
            return _PersonHome16!!
        }
        _PersonHome16 = ImageVector.Builder(
            name = "PersonHome16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.84f, 6.25f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, 0f)
                lineToRelative(3.5f, 3.11f)
                arcToRelative(1f, 1f, 0f, false, true, 0.34f, 0.75f)
                verticalLineToRelative(4.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.34f, -0.75f)
                lineToRelative(3.5f, -3.1f)
                close()
                moveTo(6.67f, 8.62f)
                arcToRelative(2f, 2f, 0f, false, false, -0.67f, 1.5f)
                verticalLineToRelative(3.8f)
                curveToRelative(-2.53f, -0.37f, -4f, -2.17f, -4f, -3.92f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(3.86f)
                lineToRelative(-0.69f, 0.62f)
                close()
                moveTo(7f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
            }
        }.build()
        return _PersonHome16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome16: ImageVector? = null

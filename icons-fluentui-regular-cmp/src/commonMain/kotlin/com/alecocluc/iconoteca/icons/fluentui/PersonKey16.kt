package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonKey16: ImageVector
    get() {
        if (_PersonKey16 != null) {
            return _PersonKey16!!
        }
        _PersonKey16 = ImageVector.Builder(
            name = "PersonKey16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 5.83f)
                verticalLineToRelative(0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, -0.7f)
                lineToRelative(2.83f, -2.84f)
                arcTo(3f, 3f, 0f, false, true, 12f, 6f)
                close()
                moveTo(8.13f, 8f)
                arcTo(4f, 4f, 0f, false, false, 8f, 9f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.04f, 0.75f, 2.15f, 2.14f, 2.68f)
                arcToRelative(2f, 2f, 0f, false, false, -0.14f, 0.73f)
                verticalLineToRelative(0.28f)
                curveTo(3.09f, 13.05f, 2f, 11.5f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(4.63f)
                close()
                moveToRelative(4.62f, -0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(7f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 7f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _PersonKey16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonKey16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTable16: ImageVector
    get() {
        if (_DocumentTable16 != null) {
            return _DocumentTable16!!
        }
        _DocumentTable16 = ImageVector.Builder(
            name = "DocumentTable16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(6f, 11f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(11f)
                close()
                moveToRelative(4f, 0.75f)
                verticalLineTo(11f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                close()
                moveTo(8f, 9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.75f)
                arcTo(0.25f, 0.25f, 0f, false, false, 9.75f, 9f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, -4.5f)
                verticalLineTo(1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 1f, 3f, 1.67f, 3f, 2.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                close()
                moveTo(5f, 9.25f)
                curveTo(5f, 8.56f, 5.56f, 8f, 6.25f, 8f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-3.5f)
                curveTo(5.56f, 13f, 5f, 12.44f, 5f, 11.75f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(9f, 4.5f)
                verticalLineTo(1.25f)
                lineTo(12.75f, 5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentTable16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTable16: ImageVector? = null

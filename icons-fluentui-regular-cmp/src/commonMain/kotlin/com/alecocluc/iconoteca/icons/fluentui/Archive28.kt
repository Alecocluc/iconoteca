package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Archive28: ImageVector
    get() {
        if (_Archive28 != null) {
            return _Archive28!!
        }
        _Archive28 = ImageVector.Builder(
            name = "Archive28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.75f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(3f, 5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(17.5f)
                curveTo(23.99f, 3f, 25f, 4f, 25f, 5.25f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.78f, -0.4f, 1.47f, -1f, 1.87f)
                verticalLineToRelative(11.13f)
                arcTo(4.75f, 4.75f, 0f, false, true, 19.25f, 25f)
                horizontalLineTo(8.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 20.25f)
                verticalLineTo(9.12f)
                curveToRelative(-0.6f, -0.4f, -1f, -1.09f, -1f, -1.87f)
                verticalLineToRelative(-2f)
                close()
                moveTo(5.5f, 9.5f)
                verticalLineToRelative(10.75f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(-0.25f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Archive28!!
    }

@Suppress("ObjectPropertyName")
private var _Archive28: ImageVector? = null

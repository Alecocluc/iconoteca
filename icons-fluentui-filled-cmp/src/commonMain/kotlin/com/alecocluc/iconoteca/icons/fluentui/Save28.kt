package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Save28: ImageVector
    get() {
        if (_Save28 != null) {
            return _Save28!!
        }
        _Save28 = ImageVector.Builder(
            name = "Save28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(15.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3f, 3.24f)
                verticalLineToRelative(-8.74f)
                curveTo(6f, 15.01f, 7f, 14f, 8.25f, 14f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(8.74f)
                curveToRelative(1.68f, -0.13f, 3f, -1.53f, 3f, -3.24f)
                verticalLineTo(8.79f)
                curveToRelative(0f, -0.87f, -0.34f, -1.7f, -0.95f, -2.3f)
                lineTo(21.5f, 3.95f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.3f, -0.95f)
                horizontalLineTo(19f)
                verticalLineToRelative(5.75f)
                curveTo(19f, 9.99f, 18f, 11f, 16.75f, 11f)
                horizontalLineToRelative(-6.5f)
                curveTo(9.01f, 11f, 8f, 10f, 8f, 8.75f)
                verticalLineTo(3f)
                close()
                moveToRelative(9.5f, 0f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(3f)
                close()
                moveToRelative(3f, 22f)
                verticalLineToRelative(-8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(25f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _Save28!!
    }

@Suppress("ObjectPropertyName")
private var _Save28: ImageVector? = null

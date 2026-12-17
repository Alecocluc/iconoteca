package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Archive24: ImageVector
    get() {
        if (_Archive24 != null) {
            return _Archive24!!
        }
        _Archive24 = ImageVector.Builder(
            name = "Archive24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(3f, 5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(13.5f)
                curveTo(19.99f, 3f, 21f, 4f, 21f, 5.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.78f, -0.4f, 1.47f, -1f, 1.87f)
                verticalLineToRelative(8.63f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16.25f, 21f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 17.25f)
                verticalLineTo(8.62f)
                curveToRelative(-0.6f, -0.4f, -1f, -1.09f, -1f, -1.87f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(5.5f, 9f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(9f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(-0.25f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Archive24!!
    }

@Suppress("ObjectPropertyName")
private var _Archive24: ImageVector? = null

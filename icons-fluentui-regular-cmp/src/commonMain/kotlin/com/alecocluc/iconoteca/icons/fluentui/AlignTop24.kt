package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignTop24: ImageVector
    get() {
        if (_AlignTop24 != null) {
            return _AlignTop24!!
        }
        _AlignTop24 = ImageVector.Builder(
            name = "AlignTop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(4f, 8.25f)
                curveTo(4f, 7.01f, 5f, 6f, 6.25f, 6f)
                horizontalLineToRelative(2.5f)
                curveTo(9.99f, 6f, 11f, 7f, 11f, 8.25f)
                verticalLineToRelative(10.5f)
                curveTo(11f, 19.99f, 10f, 21f, 8.75f, 21f)
                horizontalLineToRelative(-2.5f)
                curveTo(5.01f, 21f, 4f, 20f, 4f, 18.75f)
                verticalLineTo(8.25f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(6.75f, 0.75f)
                curveTo(13f, 7.01f, 14f, 6f, 15.25f, 6f)
                horizontalLineToRelative(2.5f)
                curveTo(18.99f, 6f, 20f, 7f, 20f, 8.25f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _AlignTop24!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTop24: ImageVector? = null

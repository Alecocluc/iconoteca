package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignLeft24: ImageVector
    get() {
        if (_AlignLeft24 != null) {
            return _AlignLeft24!!
        }
        _AlignLeft24 = ImageVector.Builder(
            name = "AlignLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2.75f)
                close()
                moveTo(8.25f, 4f)
                curveTo(7.01f, 4f, 6f, 5f, 6f, 6.25f)
                verticalLineToRelative(2.5f)
                curveTo(6f, 9.99f, 7f, 11f, 8.25f, 11f)
                horizontalLineToRelative(10.5f)
                curveTo(19.99f, 11f, 21f, 10f, 21f, 8.75f)
                verticalLineToRelative(-2.5f)
                curveTo(21f, 5.01f, 20f, 4f, 18.75f, 4f)
                horizontalLineTo(8.25f)
                close()
                moveTo(7.5f, 6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(8.25f, 13f)
                curveTo(7.01f, 13f, 6f, 14f, 6f, 15.25f)
                verticalLineToRelative(2.5f)
                curveTo(6f, 18.99f, 7f, 20f, 8.25f, 20f)
                horizontalLineToRelative(7f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-0.75f, 2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _AlignLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Desk16: ImageVector
    get() {
        if (_Desk16 != null) {
            return _Desk16!!
        }
        _Desk16 = ImageVector.Builder(
            name = "Desk16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 3f)
                curveTo(1.78f, 3f, 1f, 3.78f, 1f, 4.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.5f)
                curveTo(7.22f, 13f, 8f, 12.22f, 8f, 11.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4.75f)
                curveTo(15f, 3.78f, 14.22f, 3f, 13.25f, 3f)
                horizontalLineTo(2.75f)
                close()
                moveTo(2f, 7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, -1f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineTo(2f)
                close()
                moveToRelative(1.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Desk16!!
    }

@Suppress("ObjectPropertyName")
private var _Desk16: ImageVector? = null

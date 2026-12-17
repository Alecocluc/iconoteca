package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayoutColumnFour24: ImageVector
    get() {
        if (_LayoutColumnFour24 != null) {
            return _LayoutColumnFour24!!
        }
        _LayoutColumnFour24 = ImageVector.Builder(
            name = "LayoutColumnFour24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(7f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(-0.75f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(4f, 13.25f)
                verticalLineToRelative(-15f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(15f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(4.25f, 0f)
                verticalLineToRelative(-15f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(-2.75f)
                close()
                moveToRelative(4.25f, 0f)
                verticalLineToRelative(-15f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _LayoutColumnFour24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFour24: ImageVector? = null

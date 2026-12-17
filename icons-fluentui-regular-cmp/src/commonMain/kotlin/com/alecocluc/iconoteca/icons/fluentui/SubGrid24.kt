package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubGrid24: ImageVector
    get() {
        if (_SubGrid24 != null) {
            return _SubGrid24!!
        }
        _SubGrid24 = ImageVector.Builder(
            name = "SubGrid24",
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
                horizontalLineToRelative(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7f, 9.75f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(2.5f, 6.5f)
                verticalLineToRelative(1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.75f, 17f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-5f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4.25f, 2.75f)
                horizontalLineToRelative(-1.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(2.75f)
                close()
                moveToRelative(1.5f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17f, 14.25f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-5f)
                verticalLineTo(17f)
                close()
                moveToRelative(2.75f, -4.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-2.75f)
                horizontalLineToRelative(2.75f)
                close()
                moveToRelative(1.5f, -1.5f)
                verticalLineToRelative(-1.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14.25f, 7f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5f)
                horizontalLineTo(17f)
                close()
                moveTo(12.75f, 8.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2.75f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(-1.5f, 0f)
                verticalLineToRelative(2.75f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _SubGrid24!!
    }

@Suppress("ObjectPropertyName")
private var _SubGrid24: ImageVector? = null

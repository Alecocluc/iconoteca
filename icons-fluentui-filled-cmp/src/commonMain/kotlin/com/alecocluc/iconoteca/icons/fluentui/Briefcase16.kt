package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Briefcase16: ImageVector
    get() {
        if (_Briefcase16 != null) {
            return _Briefcase16!!
        }
        _Briefcase16 = ImageVector.Builder(
            name = "Briefcase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 11.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 11.5f)
                verticalLineTo(8.95f)
                arcTo(3.49f, 3.49f, 0f, false, false, 3.5f, 10f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.98f, 0f, 1.86f, -0.4f, 2.5f, -1.05f)
                verticalLineToRelative(2.55f)
                close()
                moveTo(9.25f, 1f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineTo(9f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineTo(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineTo(5f)
                verticalLineTo(2.75f)
                curveTo(5f, 1.78f, 5.78f, 1f, 6.75f, 1f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(-2.5f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.25f, 2f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _Briefcase16!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase16: ImageVector? = null

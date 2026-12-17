package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignCenterHorizontal16: ImageVector
    get() {
        if (_AlignCenterHorizontal16 != null) {
            return _AlignCenterHorizontal16!!
        }
        _AlignCenterHorizontal16 = ImageVector.Builder(
            name = "AlignCenterHorizontal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-1.5f)
                curveTo(9.78f, 11f, 9f, 10.22f, 9f, 9.25f)
                verticalLineTo(8f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.25f)
                curveTo(7f, 11.22f, 6.22f, 12f, 5.25f, 12f)
                horizontalLineToRelative(-1.5f)
                curveTo(2.78f, 12f, 2f, 11.22f, 2f, 10.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(2f)
                verticalLineTo(4.75f)
                curveTo(2f, 3.78f, 2.78f, 3f, 3.75f, 3f)
                horizontalLineToRelative(1.5f)
                curveTo(6.22f, 3f, 7f, 3.78f, 7f, 4.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineTo(5.75f)
                curveTo(9f, 4.78f, 9.78f, 4f, 10.75f, 4f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveTo(3f, 10.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 5.25f, 4f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                close()
                moveToRelative(7f, -1f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _AlignCenterHorizontal16!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterHorizontal16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignCenterVertical16: ImageVector
    get() {
        if (_AlignCenterVertical16 != null) {
            return _AlignCenterVertical16!!
        }
        _AlignCenterVertical16 = ImageVector.Builder(
            name = "AlignCenterVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(14f)
                horizontalLineTo(6.75f)
                curveTo(5.78f, 14f, 5f, 13.22f, 5f, 12.25f)
                verticalLineToRelative(-1.5f)
                curveTo(5f, 9.78f, 5.78f, 9f, 6.75f, 9f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineTo(5.75f)
                curveTo(4.78f, 7f, 4f, 6.22f, 4f, 5.25f)
                verticalLineToRelative(-1.5f)
                curveTo(4f, 2.78f, 4.78f, 2f, 5.75f, 2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.5f)
                curveTo(13f, 6.22f, 12.22f, 7f, 11.25f, 7f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(9f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(5.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(1f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _AlignCenterVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVertical16: ImageVector? = null

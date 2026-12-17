package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignLeft16: ImageVector
    get() {
        if (_AlignLeft16 != null) {
            return _AlignLeft16!!
        }
        _AlignLeft16 = ImageVector.Builder(
            name = "AlignLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(3.75f, 0.5f)
                curveTo(4.78f, 2f, 4f, 2.78f, 4f, 3.75f)
                verticalLineToRelative(1.5f)
                curveTo(4f, 6.22f, 4.78f, 7f, 5.75f, 7f)
                horizontalLineToRelative(6.5f)
                curveTo(13.22f, 7f, 14f, 6.22f, 14f, 5.25f)
                verticalLineToRelative(-1.5f)
                curveTo(14f, 2.78f, 13.22f, 2f, 12.25f, 2f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(5f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-6.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 5.25f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(5.75f, 9f)
                curveTo(4.78f, 9f, 4f, 9.78f, 4f, 10.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-1.5f)
                curveTo(12f, 9.78f, 11.22f, 9f, 10.25f, 9f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(5f, 10.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _AlignLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft16: ImageVector? = null

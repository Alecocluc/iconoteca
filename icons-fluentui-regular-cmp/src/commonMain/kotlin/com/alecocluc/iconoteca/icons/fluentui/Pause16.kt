package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pause16: ImageVector
    get() {
        if (_Pause16 != null) {
            return _Pause16!!
        }
        _Pause16 = ImageVector.Builder(
            name = "Pause16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 2f)
                curveTo(2.78f, 2f, 2f, 2.78f, 2f, 3.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(1.5f)
                curveTo(6.22f, 14f, 7f, 13.22f, 7f, 12.25f)
                verticalLineToRelative(-8.5f)
                curveTo(7f, 2.78f, 6.22f, 2f, 5.25f, 2f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(3f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8.5f)
                close()
                moveTo(10.75f, 2f)
                curveTo(9.78f, 2f, 9f, 2.78f, 9f, 3.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveTo(14f, 2.78f, 13.22f, 2f, 12.25f, 2f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(10f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _Pause16!!
    }

@Suppress("ObjectPropertyName")
private var _Pause16: ImageVector? = null

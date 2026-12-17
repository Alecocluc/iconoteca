package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Glance32: ImageVector
    get() {
        if (_Glance32 != null) {
            return _Glance32!!
        }
        _Glance32 = ImageVector.Builder(
            name = "Glance32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 25.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 17f, 25.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(8.5f)
                close()
                moveToRelative(-15f, -11f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-4.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 14.75f)
                verticalLineToRelative(-8.5f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(4.5f)
                curveTo(12.55f, 3f, 14f, 4.46f, 14f, 6.25f)
                verticalLineToRelative(8.5f)
                close()
                moveToRelative(15f, -7f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 17f, 7.75f)
                verticalLineToRelative(-1.5f)
                curveTo(17f, 4.45f, 18.46f, 3f, 20.25f, 3f)
                horizontalLineToRelative(5.5f)
                curveTo(27.55f, 3f, 29f, 4.46f, 29f, 6.25f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(-15f, 18f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-4.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 25.75f)
                verticalLineToRelative(-1.5f)
                curveTo(3f, 22.45f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _Glance32!!
    }

@Suppress("ObjectPropertyName")
private var _Glance32: ImageVector? = null

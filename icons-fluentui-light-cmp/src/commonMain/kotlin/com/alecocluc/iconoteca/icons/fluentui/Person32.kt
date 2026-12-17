package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Person32: ImageVector
    get() {
        if (_Person32 != null) {
            return _Person32!!
        }
        _Person32 = ImageVector.Builder(
            name = "Person32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(-6f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(-2.5f, 9f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.67f)
                curveTo(4f, 24.32f, 6.77f, 30f, 16f, 30f)
                reflectiveCurveToRelative(12f, -5.68f, 12f, -7.83f)
                verticalLineToRelative(-0.67f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(5f, 21.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 19f)
                horizontalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(0.67f)
                curveTo(27f, 23.68f, 24.77f, 29f, 16f, 29f)
                reflectiveCurveTo(5f, 23.68f, 5f, 22.17f)
                verticalLineToRelative(-0.67f)
                close()
            }
        }.build()
        return _Person32!!
    }

@Suppress("ObjectPropertyName")
private var _Person32: ImageVector? = null

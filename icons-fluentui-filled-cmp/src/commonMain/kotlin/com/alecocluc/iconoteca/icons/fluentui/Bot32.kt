package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bot32: ImageVector
    get() {
        if (_Bot32 != null) {
            return _Bot32!!
        }
        _Bot32 = ImageVector.Builder(
            name = "Bot32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-4.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 7f, 7.25f)
                verticalLineToRelative(5.5f)
                curveTo(7f, 14.55f, 8.46f, 16f, 10.25f, 16f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-5.5f)
                curveTo(25f, 5.45f, 23.54f, 4f, 21.75f, 4f)
                horizontalLineTo(17f)
                verticalLineTo(3f)
                close()
                moveTo(8.25f, 19f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 22.25f)
                verticalLineToRelative(0.45f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, 3.01f, 5.33f)
                curveTo(9.91f, 29.3f, 12.63f, 30f, 16f, 30f)
                reflectiveCurveToRelative(6.08f, -0.7f, 7.99f, -1.97f)
                arcTo(6.3f, 6.3f, 0f, false, false, 27f, 22.7f)
                verticalLineToRelative(-0.45f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(8.25f)
                close()
                moveToRelative(4.25f, -7.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, 3.5f)
                close()
                moveTo(21.25f, 10f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
            }
        }.build()
        return _Bot32!!
    }

@Suppress("ObjectPropertyName")
private var _Bot32: ImageVector? = null

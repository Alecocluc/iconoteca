package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bot32: ImageVector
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
                moveTo(9f, 7.25f)
                curveTo(9f, 6.56f, 9.56f, 6f, 10.25f, 6f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-11.5f)
                curveTo(9.56f, 14f, 9f, 13.44f, 9f, 12.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(-2f, 15f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(0.45f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, -2.12f, 3.67f)
                curveTo(21.4f, 27.35f, 19.12f, 28f, 16f, 28f)
                reflectiveCurveToRelative(-5.4f, -0.65f, -6.88f, -1.63f)
                arcTo(4.3f, 4.3f, 0f, false, true, 7f, 22.7f)
                verticalLineToRelative(-0.45f)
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
                moveToRelative(6f, -9f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveToRelative(5.25f, 1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
            }
        }.build()
        return _Bot32!!
    }

@Suppress("ObjectPropertyName")
private var _Bot32: ImageVector? = null

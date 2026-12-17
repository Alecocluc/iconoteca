package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAdd28: ImageVector
    get() {
        if (_PersonAdd28 != null) {
            return _PersonAdd28!!
        }
        _PersonAdd28 = ImageVector.Builder(
            name = "PersonAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.11f, 25.72f)
                curveToRelative(-0.4f, -0.4f, -0.74f, -0.86f, -1.04f, -1.35f)
                curveToRelative(-0.65f, 0.08f, -1.34f, 0.13f, -2.07f, 0.13f)
                curveToRelative(-5.11f, 0f, -8.5f, -2.11f, -8.5f, -4.79f)
                verticalLineToRelative(-0.85f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.5f)
                horizontalLineToRelative(8.62f)
                curveToRelative(0.24f, -0.54f, 0.53f, -1.04f, 0.88f, -1.5f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(2f, 23.43f, 6.21f, 26f, 12f, 26f)
                curveToRelative(1.1f, 0f, 2.14f, -0.1f, 3.11f, -0.28f)
                close()
                moveTo(18f, 8f)
                arcTo(6f, 6f, 0f, true, false, 6f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveTo(7.5f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(13f, 19f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(21f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(20f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _PersonAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAdd28: ImageVector? = null

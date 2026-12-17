package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAdd28: ImageVector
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
                arcTo(7.48f, 7.48f, 0f, false, true, 14.5f, 16f)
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
                moveToRelative(2.5f, 19f)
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

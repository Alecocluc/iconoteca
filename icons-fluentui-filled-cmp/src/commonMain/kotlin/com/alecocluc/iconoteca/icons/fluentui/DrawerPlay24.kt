package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrawerPlay24: ImageVector
    get() {
        if (_DrawerPlay24 != null) {
            return _DrawerPlay24!!
        }
        _DrawerPlay24 = ImageVector.Builder(
            name = "DrawerPlay24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7f, 2.11f)
                curveToRelative(0f, 0.4f, 0.42f, 0.63f, 0.76f, 0.43f)
                lineToRelative(3.53f, -2.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.86f)
                lineToRelative(-3.53f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, 0.43f)
                verticalLineToRelative(4.23f)
                close()
                moveTo(6.25f, 4f)
                horizontalLineToRelative(4.25f)
                curveToRelative(-0.2f, 0.47f, -0.34f, 0.98f, -0.42f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(5.67f)
                curveToRelative(0.13f, 0.53f, 0.32f, 1.03f, 0.56f, 1.5f)
                horizontalLineTo(4.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(4.56f)
                curveToRelative(0.38f, 0f, 0.69f, 0.31f, 0.69f, 0.7f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                verticalLineToRelative(-0.06f)
                curveToRelative(0f, -0.38f, 0.31f, -0.69f, 0.7f, -0.69f)
                horizontalLineToRelative(4.55f)
                verticalLineToRelative(-1.73f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 1.5f, -1.08f)
                verticalLineToRelative(7.56f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 18.75f)
                verticalLineTo(7.25f)
                curveTo(3f, 5.45f, 4.46f, 4f, 6.25f, 4f)
                close()
            }
        }.build()
        return _DrawerPlay24!!
    }

@Suppress("ObjectPropertyName")
private var _DrawerPlay24: ImageVector? = null

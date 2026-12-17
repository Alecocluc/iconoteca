package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrawerPlay24: ImageVector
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
                moveToRelative(6f, 2.58f)
                curveToRelative(-0.44f, 0.43f, -0.95f, 0.8f, -1.5f, 1.08f)
                verticalLineTo(14f)
                horizontalLineToRelative(-4.56f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.69f, 0.7f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                verticalLineToRelative(-0.06f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.7f, -0.69f)
                horizontalLineTo(4.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(6.23f)
                arcToRelative(6.46f, 6.46f, 0f, false, true, -0.56f, -1.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.83f)
                curveToRelative(0.08f, -0.52f, 0.22f, -1.03f, 0.42f, -1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 7.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 20.55f, 4.46f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.56f)
                close()
                moveToRelative(-1.5f, 4.31f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(3.83f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 7.35f, 0f)
                horizontalLineToRelative(3.82f)
                close()
            }
        }.build()
        return _DrawerPlay24!!
    }

@Suppress("ObjectPropertyName")
private var _DrawerPlay24: ImageVector? = null

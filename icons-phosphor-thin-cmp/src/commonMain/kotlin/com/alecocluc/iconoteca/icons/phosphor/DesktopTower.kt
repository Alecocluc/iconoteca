package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DesktopTower: ImageVector
    get() {
        if (_DesktopTower != null) {
            return _DesktopTower!!
        }
        _DesktopTower = ImageVector.Builder(
            name = "DesktopTower",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 96f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(92f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(84f)
                verticalLineTo(188f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, true, 32f, 76f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 96f)
                close()
                moveTo(208f, 68f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(36f, -52f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(80f)
                arcTo(12f, 12f, 0f, false, true, 244f, 48f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
                moveTo(192f, 172f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 192f, 172f)
                close()
            }
        }.build()
        return _DesktopTower!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopTower: ImageVector? = null

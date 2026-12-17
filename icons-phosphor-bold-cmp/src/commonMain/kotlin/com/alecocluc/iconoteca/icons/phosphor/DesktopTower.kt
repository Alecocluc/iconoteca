package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DesktopTower: ImageVector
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
                moveTo(28f, 96f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(8f)
                verticalLineTo(192f)
                horizontalLineTo(32f)
                arcTo(28f, 28f, 0f, false, true, 4f, 164f)
                verticalLineTo(96f)
                arcTo(28f, 28f, 0f, false, true, 32f, 68f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 28f, 96f)
                close()
                moveToRelative(152f, -8f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(0f, 36f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(72f, -76f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(80f)
                arcTo(20f, 20f, 0f, false, true, 252f, 48f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(156f)
                verticalLineTo(204f)
                horizontalLineToRelative(72f)
                close()
                moveTo(192f, 160f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 192f, 160f)
                close()
            }
        }.build()
        return _DesktopTower!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopTower: ImageVector? = null

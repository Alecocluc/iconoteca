package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DesktopTower: ImageVector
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
                moveTo(120f, 76f)
                verticalLineTo(188f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(15.73f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, 8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8.53f)
                horizontalLineTo(64.27f)
                arcTo(8.18f, 8.18f, 0f, false, true, 56f, 216.53f)
                arcTo(8f, 8f, 0f, false, true, 64f, 208f)
                horizontalLineTo(80f)
                verticalLineTo(192f)
                horizontalLineTo(32f)
                arcTo(24f, 24f, 0f, false, true, 8f, 168f)
                verticalLineTo(96f)
                arcTo(24f, 24f, 0f, false, true, 32f, 72f)
                horizontalLineToRelative(84f)
                arcTo(4f, 4f, 0f, false, true, 120f, 76f)
                close()
                moveTo(248f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(80f)
                arcTo(16f, 16f, 0f, false, true, 248f, 48f)
                close()
                moveTo(203.9f, 181.57f)
                arcToRelative(12f, 12f, 0f, true, false, -10.34f, 10.33f)
                arcTo(12f, 12f, 0f, false, false, 203.9f, 181.57f)
                close()
                moveTo(224f, 103.47f)
                arcTo(8.18f, 8.18f, 0f, false, false, 215.73f, 96f)
                horizontalLineTo(168.27f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, -8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8.53f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, false, 224f, 103.47f)
                close()
                moveToRelative(0f, -32f)
                arcTo(8.18f, 8.18f, 0f, false, false, 215.73f, 64f)
                horizontalLineTo(168.27f)
                arcTo(8.18f, 8.18f, 0f, false, false, 160f, 71.47f)
                arcTo(8f, 8f, 0f, false, false, 168f, 80f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, false, 224f, 71.47f)
                close()
            }
        }.build()
        return _DesktopTower!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopTower: ImageVector? = null

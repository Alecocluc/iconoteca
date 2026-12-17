package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ComputerTower: ImageVector
    get() {
        if (_ComputerTower != null) {
            return _ComputerTower!!
        }
        _ComputerTower = ImageVector.Builder(
            name = "ComputerTower",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84f, 76f)
                arcTo(12f, 12f, 0f, false, true, 96f, 64f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 76f)
                close()
                moveToRelative(12f, 52f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(212f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 64f, 20f)
                horizontalLineTo(192f)
                arcTo(20f, 20f, 0f, false, true, 212f, 40f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(68f)
                verticalLineTo(212f)
                horizontalLineTo(188f)
                close()
                moveTo(128f, 168f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 168f)
                close()
            }
        }.build()
        return _ComputerTower!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerTower: ImageVector? = null

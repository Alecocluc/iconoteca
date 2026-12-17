package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ComputerTower: ImageVector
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
                moveTo(166f, 72f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 72f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(46f, -58f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 64f, 26f)
                horizontalLineTo(192f)
                arcTo(14f, 14f, 0f, false, true, 206f, 40f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
                moveTo(128f, 170f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 170f)
                close()
            }
        }.build()
        return _ComputerTower!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerTower: ImageVector? = null

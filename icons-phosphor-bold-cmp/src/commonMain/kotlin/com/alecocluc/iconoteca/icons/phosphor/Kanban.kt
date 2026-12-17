package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Kanban: ImageVector
    get() {
        if (_Kanban != null) {
            return _Kanban!!
        }
        _Kanban = ImageVector.Builder(
            name = "Kanban",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(164f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(-12f, 64f)
                horizontalLineTo(172f)
                verticalLineTo(68f)
                horizontalLineToRelative(32f)
                close()
                moveTo(84f, 68f)
                verticalLineToRelative(40f)
                horizontalLineTo(52f)
                verticalLineTo(68f)
                close()
                moveToRelative(0f, 136f)
                horizontalLineTo(52f)
                verticalLineTo(132f)
                horizontalLineTo(84f)
                close()
                moveToRelative(24f, -64f)
                verticalLineTo(68f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(72f)
                close()
                moveToRelative(64f, 32f)
                verticalLineTo(132f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(40f)
                close()
            }
        }.build()
        return _Kanban!!
    }

@Suppress("ObjectPropertyName")
private var _Kanban: ImageVector? = null

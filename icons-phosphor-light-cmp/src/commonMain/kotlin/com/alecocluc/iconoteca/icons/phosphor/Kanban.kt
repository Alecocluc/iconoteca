package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Kanban: ImageVector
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
                moveTo(216f, 50f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(158f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 216f, 50f)
                close()
                moveToRelative(-6f, 64f)
                horizontalLineTo(166f)
                verticalLineTo(62f)
                horizontalLineToRelative(44f)
                close()
                moveTo(90f, 62f)
                verticalLineToRelative(52f)
                horizontalLineTo(46f)
                verticalLineTo(62f)
                close()
                moveToRelative(0f, 146f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(126f)
                horizontalLineTo(90f)
                close()
                moveToRelative(12f, -62f)
                verticalLineTo(62f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(84f)
                close()
                moveToRelative(106f, 32f)
                horizontalLineTo(168f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(126f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(50f)
                arcTo(2f, 2f, 0f, false, true, 208f, 178f)
                close()
            }
        }.build()
        return _Kanban!!
    }

@Suppress("ObjectPropertyName")
private var _Kanban: ImageVector? = null

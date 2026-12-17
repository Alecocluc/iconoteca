package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Kanban: ImageVector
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
                moveTo(216f, 52f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(156f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 216f, 52f)
                close()
                moveTo(92f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(124f)
                horizontalLineTo(92f)
                close()
                moveToRelative(0f, -92f)
                horizontalLineTo(44f)
                verticalLineTo(60f)
                horizontalLineTo(92f)
                close()
                moveToRelative(64f, 32f)
                horizontalLineTo(100f)
                verticalLineTo(60f)
                horizontalLineToRelative(56f)
                close()
                moveToRelative(56f, 28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(124f)
                horizontalLineToRelative(48f)
                close()
                moveToRelative(0f, -60f)
                horizontalLineTo(164f)
                verticalLineTo(60f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
        return _Kanban!!
    }

@Suppress("ObjectPropertyName")
private var _Kanban: ImageVector? = null

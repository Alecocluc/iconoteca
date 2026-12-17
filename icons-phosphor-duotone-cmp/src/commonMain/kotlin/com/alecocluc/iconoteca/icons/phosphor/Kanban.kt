package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Kanban: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 56f)
                verticalLineToRelative(64f)
                horizontalLineTo(160f)
                verticalLineTo(56f)
                close()
                moveTo(40f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                horizontalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(160f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveToRelative(-8f, 64f)
                horizontalLineTo(168f)
                verticalLineTo(64f)
                horizontalLineToRelative(40f)
                close()
                moveTo(88f, 64f)
                verticalLineToRelative(48f)
                horizontalLineTo(48f)
                verticalLineTo(64f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(48f)
                verticalLineTo(128f)
                horizontalLineTo(88f)
                close()
                moveToRelative(16f, -64f)
                verticalLineTo(64f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(64f, 32f)
                verticalLineTo(128f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(48f)
                close()
            }
        }.build()
        return _Kanban!!
    }

@Suppress("ObjectPropertyName")
private var _Kanban: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Table: ImageVector
    get() {
        if (_Table != null) {
            return _Table!!
        }
        _Table = ImageVector.Builder(
            name = "Table",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(88f, 104f)
                verticalLineToRelative(96f)
                horizontalLineTo(32f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 224f, 48f)
                close()
                moveTo(40f, 112f)
                horizontalLineTo(80f)
                verticalLineToRelative(32f)
                horizontalLineTo(40f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineTo(216f)
                verticalLineToRelative(32f)
                horizontalLineTo(96f)
                close()
                moveTo(216f, 64f)
                verticalLineTo(96f)
                horizontalLineTo(40f)
                verticalLineTo(64f)
                close()
                moveTo(40f, 160f)
                horizontalLineTo(80f)
                verticalLineToRelative(32f)
                horizontalLineTo(40f)
                close()
                moveToRelative(176f, 32f)
                horizontalLineTo(96f)
                verticalLineTo(160f)
                horizontalLineTo(216f)
                verticalLineToRelative(32f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null

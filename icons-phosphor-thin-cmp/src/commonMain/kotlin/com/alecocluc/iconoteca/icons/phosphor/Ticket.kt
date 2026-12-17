package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Ticket: ImageVector
    get() {
        if (_Ticket != null) {
            return _Ticket!!
        }
        _Ticket = ImageVector.Builder(
            name = "Ticket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.4f, 100.56f)
                arcTo(12f, 12f, 0f, false, false, 236f, 88.81f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 64f)
                verticalLineTo(88.81f)
                arcToRelative(12f, 12f, 0f, false, false, 9.6f, 11.75f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 54.88f)
                arcTo(12f, 12f, 0f, false, false, 20f, 167.19f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(167.19f)
                arcToRelative(12f, 12f, 0f, false, false, -9.6f, -11.75f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, -54.88f)
                close()
                moveTo(28f, 192f)
                verticalLineTo(167.19f)
                arcToRelative(4f, 4f, 0f, false, true, 3.2f, -3.91f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -70.56f)
                arcTo(4f, 4f, 0f, false, true, 28f, 88.81f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(92f)
                verticalLineTo(196f)
                horizontalLineTo(32f)
                arcTo(4f, 4f, 0f, false, true, 28f, 192f)
                close()
                moveToRelative(168f, -64f)
                arcToRelative(36.09f, 36.09f, 0f, false, false, 28.8f, 35.28f)
                arcToRelative(4f, 4f, 0f, false, true, 3.2f, 3.91f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(100f)
                verticalLineTo(60f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(88.81f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, 3.91f)
                arcTo(36.09f, 36.09f, 0f, false, false, 196f, 128f)
                close()
            }
        }.build()
        return _Ticket!!
    }

@Suppress("ObjectPropertyName")
private var _Ticket: ImageVector? = null

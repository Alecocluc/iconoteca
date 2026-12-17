package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Ticket: ImageVector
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
                moveTo(228f, 108.4f)
                arcToRelative(20f, 20f, 0f, false, false, 16f, -19.59f)
                verticalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 64f)
                verticalLineTo(88.81f)
                arcTo(20f, 20f, 0f, false, false, 28f, 108.4f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 39.2f)
                arcToRelative(20f, 20f, 0f, false, false, -16f, 19.59f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(167.19f)
                arcToRelative(20f, 20f, 0f, false, false, -16f, -19.59f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -39.2f)
                close()
                moveTo(36f, 170.34f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -84.68f)
                verticalLineTo(68f)
                horizontalLineTo(84f)
                verticalLineTo(188f)
                horizontalLineTo(36f)
                close()
                moveToRelative(184f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(108f)
                verticalLineTo(68f)
                horizontalLineTo(220f)
                verticalLineTo(85.66f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, 84.68f)
                close()
            }
        }.build()
        return _Ticket!!
    }

@Suppress("ObjectPropertyName")
private var _Ticket: ImageVector? = null

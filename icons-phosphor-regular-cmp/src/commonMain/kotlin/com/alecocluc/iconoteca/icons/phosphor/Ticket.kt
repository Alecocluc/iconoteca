package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Ticket: ImageVector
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
                moveTo(227.19f, 104.48f)
                arcTo(16f, 16f, 0f, false, false, 240f, 88.81f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 64f)
                verticalLineTo(88.81f)
                arcToRelative(16f, 16f, 0f, false, false, 12.81f, 15.67f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 47f)
                arcTo(16f, 16f, 0f, false, false, 16f, 167.19f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(167.19f)
                arcToRelative(16f, 16f, 0f, false, false, -12.81f, -15.67f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, -47f)
                close()
                moveTo(32f, 167.2f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -78.39f)
                verticalLineTo(64f)
                horizontalLineTo(88f)
                verticalLineTo(192f)
                horizontalLineTo(32f)
                close()
                moveToRelative(192f, 0f)
                verticalLineTo(192f)
                horizontalLineTo(104f)
                verticalLineTo(64f)
                horizontalLineTo(224f)
                verticalLineTo(88.8f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, 78.39f)
                close()
            }
        }.build()
        return _Ticket!!
    }

@Suppress("ObjectPropertyName")
private var _Ticket: ImageVector? = null

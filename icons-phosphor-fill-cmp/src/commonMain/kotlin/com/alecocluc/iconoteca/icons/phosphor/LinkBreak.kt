package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LinkBreak: ImageVector
    get() {
        if (_LinkBreak != null) {
            return _LinkBreak!!
        }
        _LinkBreak = ImageVector.Builder(
            name = "LinkBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(96f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(64f, 96f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(64.08f, 85.66f)
                lineToRelative(-7.21f, 7.21f)
                arcToRelative(38f, 38f, 0f, true, true, -53.74f, -53.74f)
                lineToRelative(7.21f, -7.21f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, 11.31f)
                lineToRelative(-7.22f, 7.21f)
                arcToRelative(22f, 22f, 0f, false, false, 31.12f, 31.12f)
                lineToRelative(7.21f, -7.22f)
                arcToRelative(8f, 8f, 0f, true, true, 11.31f, 11.32f)
                close()
                moveTo(160f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, -32f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(-3.13f, -39.13f)
                lineToRelative(-7.21f, 7.21f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, -11.31f)
                lineToRelative(7.22f, -7.21f)
                arcToRelative(22f, 22f, 0f, false, false, -31.12f, -31.12f)
                lineToRelative(-7.21f, 7.22f)
                arcToRelative(8f, 8f, 0f, true, true, -11.31f, -11.32f)
                lineToRelative(7.21f, -7.21f)
                arcToRelative(38f, 38f, 0f, true, true, 53.74f, 53.74f)
                close()
            }
        }.build()
        return _LinkBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkBreak: ImageVector? = null

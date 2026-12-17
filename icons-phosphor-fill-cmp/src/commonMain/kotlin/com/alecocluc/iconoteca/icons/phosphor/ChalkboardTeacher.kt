package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChalkboardTeacher: ImageVector
    get() {
        if (_ChalkboardTeacher != null) {
            return _ChalkboardTeacher!!
        }
        _ChalkboardTeacher = ImageVector.Builder(
            name = "ChalkboardTeacher",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(53.39f)
                arcToRelative(8f, 8f, 0f, false, false, 7.23f, -4.57f)
                arcToRelative(48f, 48f, 0f, false, true, 86.76f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 7.23f, 4.57f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(104f, 168f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 104f, 168f)
                close()
                moveToRelative(112f, 32f)
                horizontalLineTo(159.43f)
                arcToRelative(63.93f, 63.93f, 0f, false, false, -13.16f, -16f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, 7.75f)
                arcTo(63.72f, 63.72f, 0f, false, false, 48.57f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _ChalkboardTeacher!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardTeacher: ImageVector? = null

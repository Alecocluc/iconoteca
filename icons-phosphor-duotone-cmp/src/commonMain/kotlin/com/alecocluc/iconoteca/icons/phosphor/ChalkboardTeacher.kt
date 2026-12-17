package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChalkboardTeacher: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 80f)
                verticalLineToRelative(96f)
                horizontalLineTo(104f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                horizontalLineTo(64f)
                verticalLineTo(80f)
                close()
            }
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
                moveTo(80f, 144f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 80f, 144f)
                close()
                moveToRelative(136f, 56f)
                horizontalLineTo(159.43f)
                arcToRelative(64.39f, 64.39f, 0f, false, false, -28.83f, -26.16f)
                arcToRelative(40f, 40f, 0f, true, false, -53.2f, 0f)
                arcTo(64.39f, 64.39f, 0f, false, false, 48.57f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
                moveTo(56f, 96f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(88f)
                horizontalLineTo(72f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
            }
        }.build()
        return _ChalkboardTeacher!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardTeacher: ImageVector? = null

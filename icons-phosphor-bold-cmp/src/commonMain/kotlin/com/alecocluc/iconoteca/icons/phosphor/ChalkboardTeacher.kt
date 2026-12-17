package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChalkboardTeacher: ImageVector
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
                moveTo(56f, 84f)
                arcTo(12f, 12f, 0f, false, true, 68f, 72f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(68f)
                arcTo(12f, 12f, 0f, false, true, 56f, 84f)
                close()
                moveTo(236f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(149.26f)
                arcToRelative(12f, 12f, 0f, false, true, -11.4f, -8.26f)
                arcToRelative(36f, 36f, 0f, false, false, -67.74f, 0f)
                arcTo(12f, 12f, 0f, false, true, 58.74f, 220f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 56f)
                close()
                moveTo(104f, 164f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 104f, 164f)
                close()
                moveTo(212f, 60f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineToRelative(6.92f)
                arcToRelative(60.18f, 60.18f, 0f, false, true, 21.76f, -23.16f)
                arcToRelative(40f, 40f, 0f, true, true, 62.64f, 0f)
                arcTo(60.18f, 60.18f, 0f, false, true, 157.08f, 196f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _ChalkboardTeacher!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardTeacher: ImageVector? = null

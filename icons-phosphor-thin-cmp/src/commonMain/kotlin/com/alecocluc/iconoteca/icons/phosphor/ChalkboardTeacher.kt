package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChalkboardTeacher: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(53.39f)
                arcTo(4f, 4f, 0f, false, false, 57f, 209.71f)
                arcToRelative(52f, 52f, 0f, false, true, 94f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 3.61f, 2.29f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 156f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(157.08f)
                arcToRelative(60.38f, 60.38f, 0f, false, false, -34.68f, -29.07f)
                arcToRelative(36f, 36f, 0f, true, false, -36.8f, 0f)
                arcTo(60.38f, 60.38f, 0f, false, false, 50.92f, 204f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(104f, 172f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 104f, 172f)
                close()
                moveToRelative(92f, -92f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(12f)
                verticalLineTo(84f)
                horizontalLineTo(68f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcTo(4f, 4f, 0f, false, true, 196f, 80f)
                close()
            }
        }.build()
        return _ChalkboardTeacher!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardTeacher: ImageVector? = null

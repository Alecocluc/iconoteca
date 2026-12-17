package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChalkboardTeacher: ImageVector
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
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(53.39f)
                arcToRelative(6f, 6f, 0f, false, false, 5.42f, -3.43f)
                arcToRelative(50f, 50f, 0f, false, true, 90.38f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 5.42f, 3.43f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveTo(78f, 144f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 78f, 144f)
                close()
                moveToRelative(140f, 56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(158.27f)
                arcToRelative(62.34f, 62.34f, 0f, false, false, -31.48f, -27.61f)
                arcToRelative(38f, 38f, 0f, true, false, -45.58f, 0f)
                arcTo(62.34f, 62.34f, 0f, false, false, 49.73f, 202f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(198f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(10f)
                verticalLineTo(86f)
                horizontalLineTo(70f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(192f)
                arcTo(6f, 6f, 0f, false, true, 198f, 80f)
                close()
            }
        }.build()
        return _ChalkboardTeacher!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardTeacher: ImageVector? = null

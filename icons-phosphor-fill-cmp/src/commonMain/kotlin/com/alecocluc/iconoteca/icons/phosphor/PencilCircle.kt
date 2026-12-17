package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PencilCircle: ImageVector
    get() {
        if (_PencilCircle != null) {
            return _PencilCircle!!
        }
        _PencilCircle = ImageVector.Builder(
            name = "PencilCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.54f, 54.46f)
                arcTo(104f, 104f, 0f, false, false, 54.46f, 201.54f)
                arcTo(104f, 104f, 0f, false, false, 201.54f, 54.46f)
                close()
                moveTo(128f, 170.87f)
                arcToRelative(31.93f, 31.93f, 0f, false, false, -32.31f, -9.77f)
                lineTo(111f, 128f)
                horizontalLineTo(145f)
                lineToRelative(15.27f, 33.1f)
                arcTo(31.93f, 31.93f, 0f, false, false, 128f, 170.87f)
                close()
                moveToRelative(40f, 35.5f)
                arcToRelative(88f, 88f, 0f, false, true, -32f, 9.22f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
                moveToRelative(22.22f, -16.14f)
                curveToRelative(-2f, 2f, -4.08f, 3.87f, -6.22f, 5.64f)
                verticalLineTo(176f)
                arcToRelative(7.91f, 7.91f, 0f, false, false, -0.74f, -3.35f)
                lineToRelative(-48f, -104f)
                arcToRelative(8f, 8f, 0f, false, false, -14.52f, 0f)
                lineToRelative(-48f, 104f)
                arcTo(7.91f, 7.91f, 0f, false, false, 72f, 176f)
                verticalLineToRelative(19.87f)
                curveToRelative(-2.14f, -1.77f, -4.22f, -3.64f, -6.22f, -5.64f)
                arcToRelative(88f, 88f, 0f, true, true, 124.44f, 0f)
                close()
            }
        }.build()
        return _PencilCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PencilCircle: ImageVector? = null

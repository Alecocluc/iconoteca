package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MarkerCircle: ImageVector
    get() {
        if (_MarkerCircle != null) {
            return _MarkerCircle!!
        }
        _MarkerCircle = ImageVector.Builder(
            name = "MarkerCircle",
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
                moveTo(88f, 206.37f)
                verticalLineTo(176f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(30.37f)
                arcTo(88.38f, 88.38f, 0f, false, true, 88f, 206.37f)
                close()
                moveTo(104f, 136f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(24f)
                horizontalLineTo(104f)
                close()
                moveToRelative(86.22f, 54.23f)
                curveToRelative(-2f, 2f, -4.08f, 3.87f, -6.22f, 5.64f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineTo(136f)
                arcToRelative(16f, 16f, 0f, false, false, -13.74f, -15.82f)
                lineTo(143.6f, 73.3f)
                arcToRelative(16f, 16f, 0f, false, false, -31.2f, 0f)
                lineToRelative(-10.66f, 46.88f)
                arcTo(16f, 16f, 0f, false, false, 88f, 136f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(19.87f)
                curveToRelative(-2.14f, -1.77f, -4.22f, -3.64f, -6.22f, -5.64f)
                arcToRelative(88f, 88f, 0f, true, true, 124.44f, 0f)
                close()
            }
        }.build()
        return _MarkerCircle!!
    }

@Suppress("ObjectPropertyName")
private var _MarkerCircle: ImageVector? = null

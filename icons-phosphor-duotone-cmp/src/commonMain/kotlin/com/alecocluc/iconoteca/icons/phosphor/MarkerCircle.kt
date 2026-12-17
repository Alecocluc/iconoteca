package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MarkerCircle: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 211.16f)
                close()
                moveToRelative(-96f, 0f)
                close()
                moveTo(224f, 128f)
                arcTo(96f, 96f, 0f, true, false, 80f, 211.16f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(8f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(4.16f)
                lineToRelative(12f, -57.63f)
                curveToRelative(1.77f, -8.49f, 13.89f, -8.49f, 15.66f, 0f)
                lineToRelative(12f, 57.63f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(35.16f)
                arcTo(96f, 96f, 0f, false, false, 224f, 128f)
                close()
            }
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
                moveTo(104f, 144f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                horizontalLineTo(104f)
                close()
                moveToRelative(14f, -16f)
                lineToRelative(10f, -48f)
                horizontalLineToRelative(0f)
                lineToRelative(10f, 48f)
                close()
                moveToRelative(72.22f, 62.23f)
                curveToRelative(-2f, 2f, -4.08f, 3.87f, -6.22f, 5.64f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineTo(144f)
                arcToRelative(16f, 16f, 0f, false, false, -13.61f, -15.8f)
                lineTo(143.66f, 76.74f)
                arcToRelative(16f, 16f, 0f, false, false, -31.32f, 0f)
                lineTo(101.61f, 128.2f)
                arcTo(16f, 16f, 0f, false, false, 88f, 144f)
                verticalLineToRelative(16f)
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

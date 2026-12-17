package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PhotoCameraBack: ImageVector
    get() {
        if (_PhotoCameraBack != null) {
            return _PhotoCameraBack!!
        }
        _PhotoCameraBack = ImageVector.Builder(
            name = "PhotoCameraBack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(15.95f, 7f)
                lineToRelative(-1.83f, -2f)
                horizontalLineTo(9.88f)
                lineTo(8.05f, 7f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(7f)
                horizontalLineToRelative(-4.05f)
                close()
                moveTo(6f, 17f)
                lineToRelative(3f, -4f)
                lineToRelative(2.25f, 3f)
                lineToRelative(3f, -4f)
                lineTo(18f, 17f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 5f)
                horizontalLineToRelative(-3.17f)
                lineTo(15f, 3f)
                horizontalLineTo(9f)
                lineTo(7.17f, 5f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                horizontalLineToRelative(4.05f)
                lineToRelative(1.83f, -2f)
                horizontalLineToRelative(4.24f)
                lineToRelative(1.83f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-8.75f, -3f)
                lineTo(9f, 13f)
                lineToRelative(-3f, 4f)
                horizontalLineToRelative(12f)
                lineToRelative(-3.75f, -5f)
                lineToRelative(-3f, 4f)
                close()
            }
        }.build()
        return _PhotoCameraBack!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCameraBack: ImageVector? = null

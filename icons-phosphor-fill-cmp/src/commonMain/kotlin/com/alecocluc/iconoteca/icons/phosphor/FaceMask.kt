package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FaceMask: ImageVector
    get() {
        if (_FaceMask != null) {
            return _FaceMask!!
        }
        _FaceMask = ImageVector.Builder(
            name = "FaceMask",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 72f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(16f, 16f, 0f, false, false, -9.68f, -10f)
                lineTo(133.47f, 33f)
                arcToRelative(16.06f, 16.06f, 0f, false, false, -10.94f, 0f)
                lineToRelative(-80f, 29.09f)
                arcToRelative(16f, 16f, 0f, false, false, -9.68f, 10f)
                horizontalLineTo(32f)
                arcTo(32f, 32f, 0f, false, false, 0f, 104f)
                verticalLineToRelative(24f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(5.13f)
                curveToRelative(6.54f, 14.44f, 19.26f, 27.12f, 37.7f, 37.36f)
                curveToRelative(21f, 11.68f, 43.52f, 17f, 49.92f, 18.3f)
                arcToRelative(15.7f, 15.7f, 0f, false, false, 6.5f, 0f)
                curveToRelative(6.4f, -1.34f, 28.9f, -6.62f, 49.92f, -18.3f)
                curveToRelative(18.44f, -10.24f, 31.16f, -22.92f, 37.7f, -37.36f)
                horizontalLineTo(224f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineTo(104f)
                arcTo(32f, 32f, 0f, false, false, 224f, 72f)
                close()
                moveTo(32f, 144f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(104f)
                arcTo(16f, 16f, 0f, false, true, 32f, 88f)
                verticalLineToRelative(48.15f)
                arcToRelative(59.94f, 59.94f, 0f, false, false, 0.53f, 7.85f)
                close()
                moveToRelative(136f, 0f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(0f, -32f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(72f, 16f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineToRelative(-0.53f)
                arcToRelative(59.94f, 59.94f, 0f, false, false, 0.53f, -7.85f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                close()
            }
        }.build()
        return _FaceMask!!
    }

@Suppress("ObjectPropertyName")
private var _FaceMask: ImageVector? = null

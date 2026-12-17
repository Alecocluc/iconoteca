package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Educative: ImageVector
    get() {
        if (_Educative != null) {
            return _Educative!!
        }
        _Educative = ImageVector.Builder(
            name = "Educative",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 0f)
                horizontalLineTo(4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 3.998f, 4f)
                horizontalLineToRelative(16f)
                arcTo(4f, 4f, 0f, false, false, 24f, 20f)
                verticalLineTo(4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveTo(5.397f, 19.576f)
                lineToRelative(-1.828f, -1.673f)
                arcToRelative(0.316f, 0.316f, 0f, false, true, -0.018f, -0.445f)
                lineToRelative(4.004f, -4.376f)
                arcToRelative(0.314f, 0.314f, 0f, false, false, 0.009f, -0.415f)
                lineTo(3.82f, 8.217f)
                arcToRelative(0.315f, 0.315f, 0f, false, true, 0.038f, -0.443f)
                lineToRelative(1.893f, -1.595f)
                arcToRelative(0.315f, 0.315f, 0f, false, true, 0.443f, 0.038f)
                lineToRelative(5.495f, 6.537f)
                arcToRelative(0.316f, 0.316f, 0f, false, true, -0.008f, 0.417f)
                lineTo(5.84f, 19.559f)
                arcToRelative(0.315f, 0.315f, 0f, false, true, -0.442f, 0.018f)
                close()
                moveToRelative(15.147f, -0.102f)
                curveToRelative(0f, 0.174f, -0.141f, 0.315f, -0.315f, 0.315f)
                horizontalLineTo(11.74f)
                arcToRelative(0.315f, 0.315f, 0f, false, true, -0.314f, -0.315f)
                verticalLineToRelative(-2.332f)
                curveToRelative(0f, -0.174f, 0.14f, -0.315f, 0.314f, -0.315f)
                horizontalLineToRelative(8.488f)
                curveToRelative(0.174f, 0f, 0.315f, 0.14f, 0.315f, 0.315f)
                close()
            }
        }.build()
        return _Educative!!
    }

@Suppress("ObjectPropertyName")
private var _Educative: ImageVector? = null

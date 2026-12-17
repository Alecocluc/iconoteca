package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlecontaineroptimizedos: ImageVector
    get() {
        if (_Googlecontaineroptimizedos != null) {
            return _Googlecontaineroptimizedos!!
        }
        _Googlecontaineroptimizedos = ImageVector.Builder(
            name = "Googlecontaineroptimizedos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 21.6f)
                arcToRelative(9.6f, 9.6f, 0f, false, true, -5.016f, -1.416f)
                lineTo(11.28f, 17.7f)
                verticalLineToRelative(-5.4f)
                lineTo(6.612f, 9.6f)
                verticalLineToRelative(5.424f)
                lineToRelative(3.3f, 1.908f)
                lineToRelative(-4.152f, 2.4f)
                arcTo(9.6f, 9.6f, 0f, false, true, 7.296f, 3.6f)
                verticalLineToRelative(4.8f)
                lineTo(12f, 11.136f)
                lineTo(16.68f, 8.4f)
                lineTo(12f, 5.724f)
                lineTo(8.688f, 7.632f)
                verticalLineTo(2.964f)
                arcToRelative(9.6f, 9.6f, 0f, false, true, 12.372f, 5.64f)
                arcTo(9.72f, 9.72f, 0f, false, true, 21.672f, 12f)
                verticalLineToRelative(0.084f)
                lineTo(17.352f, 9.6f)
                lineToRelative(-4.68f, 2.712f)
                verticalLineToRelative(5.412f)
                lineToRelative(4.68f, -2.7f)
                verticalLineToRelative(-3.816f)
                lineToRelative(4.14f, 2.4f)
                arcTo(9.6f, 9.6f, 0f, false, true, 12f, 21.6f)
                close()
            }
        }.build()
        return _Googlecontaineroptimizedos!!
    }

@Suppress("ObjectPropertyName")
private var _Googlecontaineroptimizedos: ImageVector? = null

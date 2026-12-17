package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Laravelnova: ImageVector
    get() {
        if (_Laravelnova != null) {
            return _Laravelnova!!
        }
        _Laravelnova = ImageVector.Builder(
            name = "Laravelnova",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.333f, 4.319f)
                curveTo(16.56f, 0.386f, 9.453f, 0.632f, 4.973f, 5.057f)
                arcToRelative(7.571f, 7.571f, 0f, false, false, 0f, 10.8f)
                curveToRelative(3.018f, 2.982f, 7.912f, 2.982f, 10.931f, 0f)
                arcToRelative(3.245f, 3.245f, 0f, false, false, 0f, -4.628f)
                arcToRelative(3.342f, 3.342f, 0f, false, false, -4.685f, 0f)
                arcToRelative(1.114f, 1.114f, 0f, false, true, -1.561f, 0f)
                arcToRelative(1.082f, 1.082f, 0f, false, true, 0f, -1.543f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 7.808f, 0f)
                arcToRelative(5.408f, 5.408f, 0f, false, true, 0f, 7.714f)
                curveToRelative(-3.881f, 3.834f, -10.174f, 3.834f, -14.055f, 0f)
                arcToRelative(9.734f, 9.734f, 0f, false, true, -0.015f, -13.87f)
                curveTo(5.596f, 1.35f, 8.638f, 0f, 12f, 0f)
                curveToRelative(3.75f, 0f, 7.105f, 1.68f, 9.333f, 4.319f)
                close()
                moveToRelative(-0.714f, 16.136f)
                arcTo(12.184f, 12.184f, 0f, false, true, 12f, 24f)
                arcToRelative(12.18f, 12.18f, 0f, false, true, -9.333f, -4.319f)
                curveToRelative(4.772f, 3.933f, 11.88f, 3.687f, 16.36f, -0.738f)
                arcToRelative(7.571f, 7.571f, 0f, false, false, 0f, -10.8f)
                curveToRelative(-3.018f, -2.982f, -7.912f, -2.982f, -10.931f, 0f)
                arcToRelative(3.245f, 3.245f, 0f, false, false, 0f, 4.628f)
                arcToRelative(3.342f, 3.342f, 0f, false, false, 4.685f, 0f)
                arcToRelative(1.114f, 1.114f, 0f, false, true, 1.561f, 0f)
                arcToRelative(1.082f, 1.082f, 0f, false, true, 0f, 1.543f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, -7.808f, 0f)
                arcToRelative(5.408f, 5.408f, 0f, false, true, 0f, -7.714f)
                curveToRelative(3.881f, -3.834f, 10.174f, -3.834f, 14.055f, 0f)
                arcToRelative(9.734f, 9.734f, 0f, false, true, 0.03f, 13.855f)
                close()
            }
        }.build()
        return _Laravelnova!!
    }

@Suppress("ObjectPropertyName")
private var _Laravelnova: ImageVector? = null

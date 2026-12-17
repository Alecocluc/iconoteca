package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Purgecss: ImageVector
    get() {
        if (_Purgecss != null) {
            return _Purgecss!!
        }
        _Purgecss = ImageVector.Builder(
            name = "Purgecss",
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
                arcToRelative(12f, 12f, 0f, false, false, 9.764f, 11.791f)
                curveToRelative(0.048f, -1.003f, 0.052f, -2.55f, 0.047f, -9.967f)
                curveToRelative(0f, -5.484f, 0.003f, -9.995f, 0.013f, -10.023f)
                curveToRelative(0.028f, -0.08f, 2.26f, -0.042f, 2.678f, 0.047f)
                arcToRelative(4.903f, 4.903f, 0f, false, true, 3.078f, 2.08f)
                arcToRelative(4.834f, 4.834f, 0f, false, true, -0.7f, 6.164f)
                curveToRelative(-0.924f, 0.878f, -2.041f, 1.334f, -3.29f, 1.334f)
                curveToRelative(-0.225f, 0f, -0.29f, 0.012f, -0.305f, 0.068f)
                curveToRelative(-0.01f, 0.043f, -0.02f, 2.418f, -0.014f, 5.287f)
                verticalLineToRelative(5.196f)
                arcTo(12f, 12f, 0f, false, false, 12f, 24f)
                curveToRelative(6.627f, 0f, 12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.691f, 4.31f)
                curveToRelative(-0.013f, 0.004f, -0.017f, 0.023f, -0.02f, 0.063f)
                curveToRelative(-0.018f, 0.245f, -0.023f, 8.358f, -0.004f, 8.39f)
                curveToRelative(0.01f, 0.02f, 0.075f, -0.014f, 0.145f, -0.07f)
                curveToRelative(2.673f, -1.952f, 3.467f, -2.792f, 3.738f, -3.939f)
                curveToRelative(0.14f, -0.746f, -0.174f, -1.466f, -1.01f, -2.3f)
                curveToRelative(-0.699f, -0.72f, -1.692f, -1.358f, -2.779f, -2.099f)
                curveToRelative(-0.038f, -0.033f, -0.058f, -0.047f, -0.07f, -0.044f)
                close()
            }
        }.build()
        return _Purgecss!!
    }

@Suppress("ObjectPropertyName")
private var _Purgecss: ImageVector? = null

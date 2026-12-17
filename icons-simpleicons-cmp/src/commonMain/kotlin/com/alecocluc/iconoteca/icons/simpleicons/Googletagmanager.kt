package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googletagmanager: ImageVector
    get() {
        if (_Googletagmanager != null) {
            return _Googletagmanager!!
        }
        _Googletagmanager = ImageVector.Builder(
            name = "Googletagmanager",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.003f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, -2.121f, 5.121f)
                lineToRelative(6.865f, 6.865f)
                lineToRelative(-4.446f, 4.541f)
                lineToRelative(1.745f, 1.836f)
                arcToRelative(3.432f, 3.432f, 0f, false, true, 0.7f, 0.739f)
                lineToRelative(0.012f, 0.011f)
                lineToRelative(-0.001f, 0.002f)
                arcToRelative(3.432f, 3.432f, 0f, false, true, 0.609f, 1.953f)
                arcToRelative(3.432f, 3.432f, 0f, false, true, -0.09f, 0.78f)
                lineToRelative(7.75f, -7.647f)
                curveToRelative(0.031f, -0.029f, 0.067f, -0.05f, 0.098f, -0.08f)
                curveToRelative(0.023f, -0.023f, 0.038f, -0.052f, 0.06f, -0.076f)
                arcToRelative(2.994f, 2.994f, 0f, false, false, -0.06f, -4.166f)
                lineToRelative(-9f, -9f)
                arcTo(2.99f, 2.99f, 0f, false, false, 12.003f, 0f)
                close()
                moveTo(8.63f, 2.133f)
                lineTo(0.88f, 9.809f)
                arcToRelative(2.998f, 2.998f, 0f, false, false, 0f, 4.238f)
                lineToRelative(7.7f, 7.75f)
                arcToRelative(3.432f, 3.432f, 0f, false, true, -0.077f, -0.729f)
                arcToRelative(3.432f, 3.432f, 0f, false, true, 3.431f, -3.431f)
                arcToRelative(3.432f, 3.432f, 0f, false, true, 0.826f, 0.101f)
                lineToRelative(-5.523f, -5.81f)
                lineToRelative(4.371f, -4.373f)
                lineToRelative(-2.08f, -2.08f)
                curveToRelative(-0.903f, -0.904f, -1.193f, -2.183f, -0.898f, -3.342f)
                close()
                moveToRelative(3.304f, 16.004f)
                arcToRelative(2.932f, 2.932f, 0f, false, false, -2.931f, 2.931f)
                arcTo(2.932f, 2.932f, 0f, false, false, 11.934f, 24f)
                arcToRelative(2.932f, 2.932f, 0f, false, false, 2.932f, -2.932f)
                arcToRelative(2.932f, 2.932f, 0f, false, false, -2.932f, -2.931f)
                close()
            }
        }.build()
        return _Googletagmanager!!
    }

@Suppress("ObjectPropertyName")
private var _Googletagmanager: ImageVector? = null

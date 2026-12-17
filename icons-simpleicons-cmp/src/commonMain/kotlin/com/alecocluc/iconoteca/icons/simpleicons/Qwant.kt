package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qwant: ImageVector
    get() {
        if (_Qwant != null) {
            return _Qwant!!
        }
        _Qwant = ImageVector.Builder(
            name = "Qwant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.313f, 5.163f)
                curveToRelative(4.289f, 0f, 7.766f, 2.589f, 7.766f, 7.616f)
                curveToRelative(0f, 4.759f, -3.072f, 7.301f, -7.003f, 7.59f)
                curveToRelative(1.87f, 1.142f, 4.693f, 1.143f, 6.45f, -0.348f)
                lineToRelative(0.547f, 0.297f)
                lineToRelative(-0.615f, 3.074f)
                lineToRelative(-0.226f, 0.285f)
                curveToRelative(-3.118f, 0.918f, -5.947f, -0.099f, -7.921f, -3.329f)
                curveToRelative(-3.816f, -0.37f, -6.765f, -2.9f, -6.765f, -7.568f)
                curveToRelative(0f, -5.03f, 3.477f, -7.617f, 7.766f, -7.617f)
                close()
                moveToRelative(0f, 13.88f)
                curveToRelative(2.756f, 0f, 4.08f, -2.804f, 4.08f, -6.264f)
                curveToRelative(0f, -3.46f, -1.148f, -6.264f, -4.08f, -6.264f)
                curveToRelative(-2.85f, 0f, -4.08f, 2.805f, -4.08f, 6.264f)
                curveToRelative(0f, 3.46f, 1.182f, 6.264f, 4.08f, 6.264f)
                close()
                moveToRelative(8.719f, -16.319f)
                lineTo(18.734f, 0f)
                horizontalLineToRelative(0.263f)
                lineToRelative(0.703f, 2.725f)
                lineToRelative(2.754f, 0.71f)
                verticalLineToRelative(0.248f)
                lineToRelative(-2.754f, 0.71f)
                lineToRelative(-0.703f, 2.725f)
                horizontalLineToRelative(-0.263f)
                lineToRelative(-0.702f, -2.725f)
                lineToRelative(-2.696f, -0.695f)
                verticalLineTo(3.42f)
                close()
            }
        }.build()
        return _Qwant!!
    }

@Suppress("ObjectPropertyName")
private var _Qwant: ImageVector? = null

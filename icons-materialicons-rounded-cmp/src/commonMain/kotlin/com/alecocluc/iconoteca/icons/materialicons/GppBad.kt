package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.GppBad: ImageVector
    get() {
        if (_GppBad != null) {
            return _GppBad!!
        }
        _GppBad = ImageVector.Builder(
            name = "GppBad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.7f, 4.51f)
                lineToRelative(-6f, -2.25f)
                curveToRelative(-0.45f, -0.17f, -0.95f, -0.17f, -1.4f, 0f)
                lineToRelative(-6f, 2.25f)
                curveTo(4.52f, 4.81f, 4f, 5.55f, 4f, 6.39f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 4.94f, 3.27f, 9.57f, 7.71f, 10.83f)
                curveToRelative(0.19f, 0.05f, 0.39f, 0.05f, 0.57f, 0f)
                curveTo(16.73f, 20.66f, 20f, 16.03f, 20f, 11.09f)
                verticalLineToRelative(-4.7f)
                curveToRelative(0f, -0.84f, -0.52f, -1.58f, -1.3f, -1.88f)
                close()
                moveToRelative(-3.9f, 10.28f)
                curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.01f)
                lineTo(12f, 13.42f)
                lineToRelative(-1.39f, 1.38f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineTo(10.59f, 12f)
                lineTo(9.2f, 10.61f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineTo(12f, 10.59f)
                lineToRelative(1.39f, -1.39f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineTo(13.42f, 12f)
                lineToRelative(1.38f, 1.38f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                close()
            }
        }.build()
        return _GppBad!!
    }

@Suppress("ObjectPropertyName")
private var _GppBad: ImageVector? = null

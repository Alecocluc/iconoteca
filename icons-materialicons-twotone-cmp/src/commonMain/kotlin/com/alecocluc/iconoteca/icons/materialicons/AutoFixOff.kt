package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AutoFixOff: ImageVector
    get() {
        if (_AutoFixOff != null) {
            return _AutoFixOff!!
        }
        _AutoFixOff = ImageVector.Builder(
            name = "AutoFixOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(4.417f, 18.174f)
                lineToRelative(5.466f, -5.466f)
                lineToRelative(1.414f, 1.414f)
                lineToRelative(-5.466f, 5.466f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20f, 7f)
                lineToRelative(0.94f, -2.06f)
                lineTo(23f, 4f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(20f, 1f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(17f, 4f)
                lineToRelative(2.06f, 0.94f)
                close()
                moveToRelative(-5.83f, 1.42f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.46f, 1.46f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(2.17f, -2.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.83f, -2.83f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, -0.7f, -0.29f)
                curveToRelative(-0.26f, 0f, -0.51f, 0.1f, -0.71f, 0.29f)
                lineToRelative(-2.17f, 2.17f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.47f, -1.45f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(7.07f, 7.07f)
                lineToRelative(-6.17f, 6.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.83f, 2.83f)
                curveToRelative(0.2f, 0.2f, 0.45f, 0.3f, 0.71f, 0.3f)
                reflectiveCurveToRelative(0.51f, -0.1f, 0.71f, -0.29f)
                lineToRelative(6.17f, -6.17f)
                lineToRelative(7.07f, 7.07f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveToRelative(3.02f, 16.78f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(5.46f, -5.46f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-5.46f, 5.46f)
                close()
            }
        }.build()
        return _AutoFixOff!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFixOff: ImageVector? = null

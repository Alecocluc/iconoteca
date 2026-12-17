package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AutoFixHigh: ImageVector
    get() {
        if (_AutoFixHigh != null) {
            return _AutoFixHigh!!
        }
        _AutoFixHigh = ImageVector.Builder(
            name = "AutoFixHigh",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(4.415f, 18.167f)
                lineToRelative(7.17f, -7.17f)
                lineToRelative(1.414f, 1.414f)
                lineToRelative(-7.17f, 7.17f)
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
                moveTo(8.5f, 7f)
                lineToRelative(0.94f, -2.06f)
                lineTo(11.5f, 4f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(8.5f, 1f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(5.5f, 4f)
                lineToRelative(2.06f, 0.94f)
                close()
                moveTo(20f, 12.5f)
                lineToRelative(-0.94f, 2.06f)
                lineToRelative(-2.06f, 0.94f)
                lineToRelative(2.06f, 0.94f)
                lineToRelative(0.94f, 2.06f)
                lineToRelative(0.94f, -2.06f)
                lineTo(23f, 15.5f)
                lineToRelative(-2.06f, -0.94f)
                close()
                moveToRelative(-2.29f, -3.38f)
                lineToRelative(-2.83f, -2.83f)
                curveToRelative(-0.2f, -0.19f, -0.45f, -0.29f, -0.71f, -0.29f)
                curveToRelative(-0.26f, 0f, -0.51f, 0.1f, -0.71f, 0.29f)
                lineTo(2.29f, 17.46f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.83f, 2.83f)
                curveToRelative(0.2f, 0.2f, 0.45f, 0.3f, 0.71f, 0.3f)
                reflectiveCurveToRelative(0.51f, -0.1f, 0.71f, -0.29f)
                lineToRelative(11.17f, -11.17f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                close()
                moveTo(5.83f, 19.59f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(11.59f, 11f)
                lineTo(13f, 12.41f)
                lineToRelative(-7.17f, 7.18f)
                close()
                moveTo(14.41f, 11f)
                lineTo(13f, 9.59f)
                lineToRelative(1.17f, -1.17f)
                lineToRelative(1.41f, 1.41f)
                lineTo(14.41f, 11f)
                close()
            }
        }.build()
        return _AutoFixHigh!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFixHigh: ImageVector? = null

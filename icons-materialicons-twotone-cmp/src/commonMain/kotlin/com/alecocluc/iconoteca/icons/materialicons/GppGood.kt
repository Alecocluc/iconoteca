package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.GppGood: ImageVector
    get() {
        if (_GppGood != null) {
            return _GppGood!!
        }
        _GppGood = ImageVector.Builder(
            name = "GppGood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 6.31f)
                verticalLineToRelative(4.78f)
                curveToRelative(0f, 4f, 2.55f, 7.7f, 6f, 8.83f)
                curveToRelative(3.45f, -1.13f, 6f, -4.82f, 6f, -8.83f)
                verticalLineTo(6.31f)
                lineToRelative(-6f, -2.12f)
                lineToRelative(-6f, 2.12f)
                close()
                moveToRelative(10.6f, 3.57f)
                lineToRelative(-5.66f, 5.66f)
                lineTo(7.4f, 12f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.24f, -4.24f)
                lineToRelative(1.43f, 1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                lineTo(4f, 5f)
                verticalLineToRelative(6.09f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(4.59f, -1.15f, 8f, -5.86f, 8f, -10.91f)
                verticalLineTo(5f)
                lineToRelative(-8f, -3f)
                close()
                moveToRelative(6f, 9.09f)
                curveToRelative(0f, 4f, -2.55f, 7.7f, -6f, 8.83f)
                curveToRelative(-3.45f, -1.13f, -6f, -4.82f, -6f, -8.83f)
                verticalLineTo(6.31f)
                lineToRelative(6f, -2.12f)
                lineToRelative(6f, 2.12f)
                verticalLineToRelative(4.78f)
                close()
                moveToRelative(-9.18f, -0.5f)
                lineTo(7.4f, 12f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(5.66f, -5.66f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(-2.13f, -2.12f)
                close()
            }
        }.build()
        return _GppGood!!
    }

@Suppress("ObjectPropertyName")
private var _GppGood: ImageVector? = null

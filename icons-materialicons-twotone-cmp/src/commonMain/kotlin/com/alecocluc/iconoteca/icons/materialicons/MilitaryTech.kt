package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MilitaryTech: ImageVector
    get() {
        if (_MilitaryTech != null) {
            return _MilitaryTech!!
        }
        _MilitaryTech = ImageVector.Builder(
            name = "MilitaryTech",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(13f, 11.07f)
                lineToRelative(2f, -1.2f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(9f, 4f)
                verticalLineToRelative(5.87f)
                lineToRelative(2f, 1.2f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 10.43f)
                verticalLineTo(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(8.43f)
                curveToRelative(0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f)
                lineToRelative(4.18f, 2.51f)
                lineToRelative(-0.99f, 2.34f)
                lineToRelative(-3.41f, 0.29f)
                lineToRelative(2.59f, 2.24f)
                lineTo(9.07f, 22f)
                lineTo(12f, 20.23f)
                lineTo(14.93f, 22f)
                lineToRelative(-0.78f, -3.33f)
                lineToRelative(2.59f, -2.24f)
                lineToRelative(-3.41f, -0.29f)
                lineToRelative(-0.99f, -2.34f)
                lineToRelative(4.18f, -2.51f)
                curveToRelative(0.3f, -0.18f, 0.48f, -0.5f, 0.48f, -0.86f)
                close()
                moveToRelative(-6f, 0.64f)
                lineToRelative(-2f, -1.2f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7.07f)
                close()
                moveToRelative(4f, -1.2f)
                lineToRelative(-2f, 1.2f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5.87f)
                close()
            }
        }.build()
        return _MilitaryTech!!
    }

@Suppress("ObjectPropertyName")
private var _MilitaryTech: ImageVector? = null

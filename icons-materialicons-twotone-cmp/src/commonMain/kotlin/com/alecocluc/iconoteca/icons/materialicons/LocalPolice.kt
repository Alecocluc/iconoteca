package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LocalPolice: ImageVector
    get() {
        if (_LocalPolice != null) {
            return _LocalPolice!!
        }
        _LocalPolice = ImageVector.Builder(
            name = "LocalPolice",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 3.19f)
                lineTo(5f, 6.3f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.52f, 2.98f, 8.69f, 7f, 9.93f)
                curveToRelative(4.02f, -1.23f, 7f, -5.41f, 7f, -9.93f)
                verticalLineTo(6.3f)
                lineToRelative(-7f, -3.11f)
                close()
                moveToRelative(2.5f, 9.4f)
                lineToRelative(0.9f, 3.88f)
                lineToRelative(-3.4f, -2.05f)
                lineToRelative(-3.4f, 2.05f)
                lineToRelative(0.9f, -3.87f)
                lineToRelative(-3f, -2.59f)
                lineToRelative(3.96f, -0.34f)
                lineTo(12f, 6.02f)
                lineToRelative(1.54f, 3.64f)
                lineToRelative(3.96f, 0.34f)
                lineToRelative(-3f, 2.59f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.5f, 12.59f)
                lineToRelative(0.9f, 3.88f)
                lineToRelative(-3.4f, -2.05f)
                lineToRelative(-3.4f, 2.05f)
                lineToRelative(0.9f, -3.87f)
                lineToRelative(-3f, -2.59f)
                lineToRelative(3.96f, -0.34f)
                lineTo(12f, 6.02f)
                lineToRelative(1.54f, 3.64f)
                lineToRelative(3.96f, 0.34f)
                lineToRelative(-3f, 2.59f)
                close()
                moveTo(12f, 3.19f)
                lineToRelative(7f, 3.11f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.52f, -2.98f, 8.69f, -7f, 9.93f)
                curveToRelative(-4.02f, -1.24f, -7f, -5.41f, -7f, -9.93f)
                verticalLineTo(6.3f)
                lineToRelative(7f, -3.11f)
                moveTo(12f, 1f)
                lineTo(3f, 5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 5.55f, 3.84f, 10.74f, 9f, 12f)
                curveToRelative(5.16f, -1.26f, 9f, -6.45f, 9f, -12f)
                verticalLineTo(5f)
                lineToRelative(-9f, -4f)
                close()
            }
        }.build()
        return _LocalPolice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPolice: ImageVector? = null

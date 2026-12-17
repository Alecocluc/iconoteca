package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.StarBorderPurple500: ImageVector
    get() {
        if (_StarBorderPurple500 != null) {
            return _StarBorderPurple500!!
        }
        _StarBorderPurple500 = ImageVector.Builder(
            name = "StarBorderPurple500",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 8.89f)
                lineToRelative(0.94f, 3.11f)
                horizontalLineToRelative(2.82f)
                lineToRelative(-2.27f, 1.62f)
                lineToRelative(0.93f, 3.01f)
                lineTo(12f, 14.79f)
                lineToRelative(-2.42f, 1.84f)
                lineToRelative(0.93f, -3.01f)
                lineTo(8.24f, 12f)
                horizontalLineToRelative(2.82f)
                lineTo(12f, 8.89f)
                moveTo(9.58f, 10f)
                horizontalLineTo(5.12f)
                curveToRelative(-0.97f, 0f, -1.37f, 1.25f, -0.58f, 1.81f)
                lineToRelative(3.64f, 2.6f)
                lineToRelative(-1.43f, 4.61f)
                curveToRelative(-0.29f, 0.93f, 0.79f, 1.68f, 1.56f, 1.09f)
                lineToRelative(3.69f, -2.8f)
                lineToRelative(3.69f, 2.81f)
                curveToRelative(0.77f, 0.59f, 1.85f, -0.16f, 1.56f, -1.09f)
                lineToRelative(-1.43f, -4.61f)
                lineToRelative(3.64f, -2.6f)
                curveToRelative(0.79f, -0.57f, 0.39f, -1.81f, -0.58f, -1.81f)
                horizontalLineToRelative(-4.46f)
                lineToRelative(-1.47f, -4.84f)
                curveToRelative(-0.29f, -0.95f, -1.63f, -0.95f, -1.91f, 0f)
                lineTo(9.58f, 10f)
                close()
            }
        }.build()
        return _StarBorderPurple500!!
    }

@Suppress("ObjectPropertyName")
private var _StarBorderPurple500: ImageVector? = null

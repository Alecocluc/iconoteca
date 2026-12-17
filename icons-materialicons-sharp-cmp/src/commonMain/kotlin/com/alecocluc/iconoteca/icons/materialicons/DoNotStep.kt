package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DoNotStep: ImageVector
    get() {
        if (_DoNotStep != null) {
            return _DoNotStep!!
        }
        _DoNotStep = ImageVector.Builder(
            name = "DoNotStep",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(1.39f, 4.22f)
                lineToRelative(8.24f, 8.24f)
                lineToRelative(-0.69f, 0.72f)
                lineToRelative(-2.07f, -2.08f)
                curveToRelative(-0.11f, 0.4f, -0.26f, 0.78f, -0.45f, 1.12f)
                lineToRelative(1.75f, 1.75f)
                lineToRelative(-0.69f, 0.72f)
                lineToRelative(-1.63f, -1.63f)
                curveToRelative(-0.24f, 0.29f, -0.5f, 0.56f, -0.77f, 0.8f)
                lineToRelative(1.63f, 1.63f)
                lineToRelative(-0.7f, 0.72f)
                lineToRelative(-1.74f, -1.74f)
                curveToRelative(-1.44f, 0.96f, -2.93f, 1.35f, -3.27f, 1.45f)
                verticalLineTo(20f)
                horizontalLineToRelative(9.5f)
                lineToRelative(3.33f, -3.33f)
                lineToRelative(5.94f, 5.94f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveToRelative(17.12f, 11.46f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.48f, -4.48f)
                lineTo(23f, 11.2f)
                lineToRelative(-4.49f, 4.48f)
                close()
                moveToRelative(2.37f, -6.6f)
                lineToRelative(-4.48f, 4.48f)
                lineToRelative(-7.1f, -7.09f)
                lineTo(13.8f, 2f)
                lineToRelative(7.08f, 7.08f)
                close()
            }
        }.build()
        return _DoNotStep!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotStep: ImageVector? = null

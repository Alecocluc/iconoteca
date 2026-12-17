package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LocalPolice: ImageVector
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
            ) {
                moveToRelative(14.5f, 12.59f)
                lineToRelative(0.63f, 2.73f)
                curveToRelative(0.1f, 0.43f, -0.37f, 0.77f, -0.75f, 0.54f)
                lineTo(12f, 14.42f)
                lineToRelative(-2.39f, 1.44f)
                arcToRelative(0.502f, 0.502f, 0f, false, true, -0.75f, -0.54f)
                lineToRelative(0.64f, -2.72f)
                lineToRelative(-2.1f, -1.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.28f, -0.88f)
                lineToRelative(2.78f, -0.24f)
                lineToRelative(1.08f, -2.56f)
                curveToRelative(0.17f, -0.41f, 0.75f, -0.41f, 0.92f, 0f)
                lineToRelative(1.08f, 2.55f)
                lineToRelative(2.78f, 0.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.28f, 0.88f)
                lineToRelative(-2.1f, 1.81f)
                close()
                moveTo(4.19f, 4.47f)
                curveTo(3.47f, 4.79f, 3f, 5.51f, 3f, 6.3f)
                verticalLineTo(11f)
                curveToRelative(0f, 5.55f, 3.84f, 10.74f, 9f, 12f)
                curveToRelative(5.16f, -1.26f, 9f, -6.45f, 9f, -12f)
                verticalLineTo(6.3f)
                curveToRelative(0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f)
                lineToRelative(-7f, -3.11f)
                curveToRelative(-0.52f, -0.23f, -1.11f, -0.23f, -1.62f, 0f)
                lineToRelative(-7f, 3.11f)
                close()
            }
        }.build()
        return _LocalPolice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPolice: ImageVector? = null

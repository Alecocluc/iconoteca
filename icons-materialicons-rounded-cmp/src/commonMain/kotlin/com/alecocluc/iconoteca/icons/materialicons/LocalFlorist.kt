package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LocalFlorist: ImageVector
    get() {
        if (_LocalFlorist != null) {
            return _LocalFlorist!!
        }
        _LocalFlorist = ImageVector.Builder(
            name = "LocalFlorist",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                curveToRelative(4.56f, 0f, 8.33f, -3.4f, 8.92f, -7.8f)
                curveToRelative(0.09f, -0.64f, -0.48f, -1.21f, -1.12f, -1.12f)
                curveToRelative(-4.4f, 0.59f, -7.8f, 4.36f, -7.8f, 8.92f)
                close()
                moveTo(5.6f, 10.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.92f, 2.06f)
                lineToRelative(-0.02f, 0.19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                lineToRelative(-0.02f, -0.19f)
                curveToRelative(0.4f, 0.28f, 0.89f, 0.44f, 1.42f, 0.44f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                curveToRelative(0f, -1f, -0.59f, -1.85f, -1.43f, -2.25f)
                curveToRelative(0.84f, -0.4f, 1.43f, -1.25f, 1.43f, -2.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.92f, -2.06f)
                lineToRelative(0.02f, -0.19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                lineToRelative(0.02f, 0.19f)
                curveToRelative(-0.4f, -0.28f, -0.89f, -0.44f, -1.42f, -0.44f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                curveToRelative(0f, 1f, 0.59f, 1.85f, 1.43f, 2.25f)
                curveToRelative(-0.84f, 0.4f, -1.43f, 1.25f, -1.43f, 2.25f)
                close()
                moveTo(12f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(-8.92f, 8.7f)
                curveTo(3.67f, 18.6f, 7.44f, 22f, 12f, 22f)
                curveToRelative(0f, -4.56f, -3.4f, -8.33f, -7.8f, -8.92f)
                curveToRelative(-0.64f, -0.09f, -1.21f, 0.48f, -1.12f, 1.12f)
                close()
            }
        }.build()
        return _LocalFlorist!!
    }

@Suppress("ObjectPropertyName")
private var _LocalFlorist: ImageVector? = null

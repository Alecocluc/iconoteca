package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TaskAlt: ImageVector
    get() {
        if (_TaskAlt != null) {
            return _TaskAlt!!
        }
        _TaskAlt = ImageVector.Builder(
            name = "TaskAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.29f, 5.89f)
                lineToRelative(-10f, 10f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(9.29f, -9.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveToRelative(-5.52f, -3.15f)
                curveToRelative(-1.69f, -0.69f, -3.61f, -0.93f, -5.61f, -0.57f)
                curveToRelative(-4.07f, 0.73f, -7.32f, 4.01f, -8.01f, 8.08f)
                arcToRelative(10.009f, 10.009f, 0f, false, false, 11.19f, 11.66f)
                curveToRelative(3.96f, -0.51f, 7.28f, -3.46f, 8.32f, -7.31f)
                curveToRelative(0.4f, -1.47f, 0.44f, -2.89f, 0.21f, -4.22f)
                curveToRelative(-0.13f, -0.8f, -1.12f, -1.11f, -1.7f, -0.54f)
                curveToRelative(-0.23f, 0.23f, -0.33f, 0.57f, -0.27f, 0.89f)
                curveToRelative(0.22f, 1.33f, 0.12f, 2.75f, -0.52f, 4.26f)
                curveToRelative(-1.16f, 2.71f, -3.68f, 4.7f, -6.61f, 4.97f)
                curveToRelative(-5.1f, 0.47f, -9.33f, -3.85f, -8.7f, -8.98f)
                curveToRelative(0.43f, -3.54f, 3.28f, -6.42f, 6.81f, -6.91f)
                curveToRelative(1.73f, -0.24f, 3.37f, 0.09f, 4.77f, 0.81f)
                arcToRelative(1.003f, 1.003f, 0f, false, false, 0.93f, -1.78f)
                curveToRelative(-0.27f, -0.12f, -0.54f, -0.25f, -0.81f, -0.36f)
                close()
            }
        }.build()
        return _TaskAlt!!
    }

@Suppress("ObjectPropertyName")
private var _TaskAlt: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Call24: ImageVector
    get() {
        if (_Call24 != null) {
            return _Call24!!
        }
        _Call24 = ImageVector.Builder(
            name = "Call24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.77f, 2.44f)
                lineToRelative(1.08f, -0.35f)
                curveToRelative(1f, -0.32f, 2.09f, 0.2f, 2.52f, 1.22f)
                lineToRelative(0.86f, 2.03f)
                curveToRelative(0.37f, 0.88f, 0.16f, 1.92f, -0.52f, 2.57f)
                lineToRelative(-1.9f, 1.8f)
                arcToRelative(8.68f, 8.68f, 0f, false, false, 3.36f, 5.77f)
                lineToRelative(2.28f, -0.76f)
                curveToRelative(0.86f, -0.29f, 1.8f, 0.04f, 2.33f, 0.82f)
                lineToRelative(1.23f, 1.8f)
                curveToRelative(0.62f, 0.91f, 0.5f, 2.16f, -0.26f, 2.93f)
                lineToRelative(-0.81f, 0.82f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, -3.06f, 0.77f)
                curveToRelative(-2.53f, -0.79f, -4.87f, -3.14f, -7f, -7.05f)
                curveTo(5.75f, 10.9f, 5f, 7.57f, 5.62f, 4.84f)
                arcToRelative(3.26f, 3.26f, 0f, false, true, 2.15f, -2.4f)
                close()
            }
        }.build()
        return _Call24!!
    }

@Suppress("ObjectPropertyName")
private var _Call24: ImageVector? = null

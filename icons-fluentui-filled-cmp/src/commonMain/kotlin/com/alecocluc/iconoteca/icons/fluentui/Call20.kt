package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Call20: ImageVector
    get() {
        if (_Call20 != null) {
            return _Call20!!
        }
        _Call20 = ImageVector.Builder(
            name = "Call20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.99f, 2.07f)
                arcTo(2f, 2f, 0f, false, true, 9.3f, 3f)
                lineToRelative(0.08f, 0.15f)
                lineToRelative(0.66f, 1.47f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.44f, 2.72f)
                lineToRelative(-0.13f, 0.13f)
                lineToRelative(-1.05f, 0.98f)
                curveToRelative(-0.19f, 0.17f, -0.04f, 0.86f, 0.64f, 2.04f)
                curveToRelative(0.6f, 1.06f, 1.1f, 1.56f, 1.35f, 1.58f)
                horizontalLineToRelative(0.1f)
                lineToRelative(2.05f, -0.64f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.56f, 0.45f)
                lineToRelative(0.1f, 0.11f)
                lineToRelative(1.35f, 1.88f)
                arcToRelative(2f, 2f, 0f, false, true, -0.13f, 2.5f)
                lineToRelative(-0.12f, 0.12f)
                lineToRelative(-0.54f, 0.52f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.72f, 0.7f)
                curveToRelative(-1.93f, -0.78f, -3.69f, -2.56f, -5.29f, -5.33f)
                reflectiveCurveTo(3.52f, 7.2f, 3.82f, 5.14f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.26f, -2.8f)
                lineToRelative(0.19f, -0.06f)
                lineToRelative(0.72f, -0.21f)
                close()
            }
        }.build()
        return _Call20!!
    }

@Suppress("ObjectPropertyName")
private var _Call20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Thinking20: ImageVector
    get() {
        if (_Thinking20 != null) {
            return _Thinking20!!
        }
        _Thinking20 = ImageVector.Builder(
            name = "Thinking20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.7f, 2.64f)
                arcTo(4f, 4f, 0f, false, true, 10f, 2f)
                arcToRelative(3.56f, 3.56f, 0f, false, true, 3.52f, 2.1f)
                curveToRelative(0.33f, 0.7f, 0.43f, 1.44f, 0.46f, 1.92f)
                curveToRelative(0.65f, 0.05f, 1.31f, 0.2f, 1.86f, 0.56f)
                curveTo(16.56f, 7.06f, 17f, 7.85f, 17f, 9f)
                curveToRelative(0f, 1.17f, -0.44f, 1.97f, -1.16f, 2.44f)
                curveToRelative(-0.69f, 0.45f, -1.56f, 0.56f, -2.34f, 0.56f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.79f, 0f, -1.66f, -0.13f, -2.34f, -0.58f)
                curveTo(3.44f, 10.94f, 3f, 10.15f, 3f, 9f)
                reflectiveCurveToRelative(0.44f, -1.94f, 1.16f, -2.42f)
                curveToRelative(0.55f, -0.36f, 1.2f, -0.51f, 1.86f, -0.56f)
                curveToRelative(0.03f, -0.48f, 0.13f, -1.21f, 0.46f, -1.92f)
                curveToRelative(0.25f, -0.53f, 0.63f, -1.06f, 1.21f, -1.46f)
                close()
                moveTo(10f, 15f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _Thinking20!!
    }

@Suppress("ObjectPropertyName")
private var _Thinking20: ImageVector? = null

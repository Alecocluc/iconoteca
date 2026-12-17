package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCurveDownLeft28: ImageVector
    get() {
        if (_ArrowCurveDownLeft28 != null) {
            return _ArrowCurveDownLeft28!!
        }
        _ArrowCurveDownLeft28 = ImageVector.Builder(
            name = "ArrowCurveDownLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.87f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.37f, 1.37f)
                curveTo(15.14f, 7.36f, 15f, 11.47f, 15f, 15f)
                verticalLineToRelative(7.09f)
                lineToRelative(4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-6f, -6f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineToRelative(4.3f, 4.3f)
                verticalLineTo(15f)
                curveToRelative(0f, -3.48f, 0.06f, -8.76f, 5.5f, -11.87f)
                arcToRelative(1f, 1f, 0f, false, true, 1.37f, 0.37f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft28: ImageVector? = null

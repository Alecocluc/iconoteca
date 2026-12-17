package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCurveDownLeft16: ImageVector
    get() {
        if (_ArrowCurveDownLeft16 != null) {
            return _ArrowCurveDownLeft16!!
        }
        _ArrowCurveDownLeft16 = ImageVector.Builder(
            name = "ArrowCurveDownLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.15f, 1.38f)
                curveToRelative(0.2f, 0.36f, 0.08f, 0.82f, -0.28f, 1.02f)
                curveTo(8.46f, 3.78f, 8.25f, 6.03f, 8.25f, 8f)
                verticalLineToRelative(4.44f)
                lineToRelative(2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.22f, 2.22f)
                verticalLineTo(8f)
                curveToRelative(0f, -2.03f, 0.2f, -5.08f, 3.38f, -6.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, 0.28f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft16: ImageVector? = null

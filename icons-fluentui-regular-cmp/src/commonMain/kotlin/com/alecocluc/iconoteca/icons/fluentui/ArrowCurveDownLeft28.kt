package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCurveDownLeft28: ImageVector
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
                moveTo(19.4f, 3.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.02f, -0.28f)
                curveTo(13.08f, 6.13f, 13f, 11.27f, 13f, 14.75f)
                verticalLineToRelative(7.69f)
                lineToRelative(-4.72f, -4.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(6f, 6f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(6f, -6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-4.72f, 4.72f)
                verticalLineToRelative(-7.69f)
                curveToRelative(0f, -3.52f, 0.13f, -7.78f, 4.62f, -10.35f)
                curveToRelative(0.36f, -0.2f, 0.49f, -0.66f, 0.28f, -1.02f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft28: ImageVector? = null

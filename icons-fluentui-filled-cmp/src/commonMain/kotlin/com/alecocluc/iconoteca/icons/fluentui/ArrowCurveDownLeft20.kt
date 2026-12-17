package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCurveDownLeft20: ImageVector
    get() {
        if (_ArrowCurveDownLeft20 != null) {
            return _ArrowCurveDownLeft20!!
        }
        _ArrowCurveDownLeft20 = ImageVector.Builder(
            name = "ArrowCurveDownLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.39f, 3.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.78f, -1.28f)
                arcToRelative(7.2f, 7.2f, 0f, false, false, -2.98f, 3.13f)
                arcTo(11.6f, 11.6f, 0f, false, false, 8.75f, 10f)
                verticalLineToRelative(5.44f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4f, 4f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-2.72f, 2.72f)
                verticalLineTo(10f)
                curveToRelative(0f, -1.95f, 0.25f, -3.32f, 0.74f, -4.37f)
                arcToRelative(5.71f, 5.71f, 0f, false, true, 2.4f, -2.49f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft20: ImageVector? = null

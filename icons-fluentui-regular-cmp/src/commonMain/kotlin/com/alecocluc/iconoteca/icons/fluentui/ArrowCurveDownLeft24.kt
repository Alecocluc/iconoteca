package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCurveDownLeft24: ImageVector
    get() {
        if (_ArrowCurveDownLeft24 != null) {
            return _ArrowCurveDownLeft24!!
        }
        _ArrowCurveDownLeft24 = ImageVector.Builder(
            name = "ArrowCurveDownLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.4f, 3.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.02f, -0.28f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, -3.92f, 4.7f)
                arcToRelative(15.4f, 15.4f, 0f, false, false, -0.46f, 4.55f)
                verticalLineTo(18.44f)
                lineToRelative(-3.72f, -3.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(5f, 5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-3.72f, 3.72f)
                verticalLineToRelative(-6.07f)
                curveToRelative(0f, -1.41f, 0f, -2.8f, 0.4f, -4.13f)
                arcToRelative(6.43f, 6.43f, 0f, false, true, 3.22f, -3.84f)
                curveToRelative(0.36f, -0.2f, 0.49f, -0.66f, 0.28f, -1.02f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft24: ImageVector? = null

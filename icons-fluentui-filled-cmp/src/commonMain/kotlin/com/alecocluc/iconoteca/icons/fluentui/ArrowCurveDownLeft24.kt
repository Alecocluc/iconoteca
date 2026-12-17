package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCurveDownLeft24: ImageVector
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
                moveTo(16.87f, 3.25f)
                arcToRelative(1f, 1f, 0f, false, true, -0.37f, 1.37f)
                arcToRelative(6.18f, 6.18f, 0f, false, false, -3.12f, 3.7f)
                arcToRelative(13.87f, 13.87f, 0f, false, false, -0.38f, 4.06f)
                verticalLineToRelative(5.46f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineToRelative(3.3f, 3.3f)
                verticalLineToRelative(-5.49f)
                curveToRelative(0f, -1.37f, -0.01f, -3.02f, 0.47f, -4.61f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 4.03f, -4.86f)
                arcToRelative(1f, 1f, 0f, false, true, 1.37f, 0.37f)
                close()
            }
        }.build()
        return _ArrowCurveDownLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCurveDownLeft24: ImageVector? = null

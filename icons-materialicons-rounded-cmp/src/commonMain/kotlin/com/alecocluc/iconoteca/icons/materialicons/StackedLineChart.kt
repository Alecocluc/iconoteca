package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.StackedLineChart: ImageVector
    get() {
        if (_StackedLineChart != null) {
            return _StackedLineChart!!
        }
        _StackedLineChart = ImageVector.Builder(
            name = "StackedLineChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.79f, 14.78f)
                lineToRelative(-0.09f, -0.09f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineToRelative(6.09f, -6.1f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineToRelative(3.29f, 3.29f)
                lineToRelative(6.39f, -7.18f)
                arcToRelative(1f, 1f, 0f, false, true, 1.45f, -0.04f)
                curveToRelative(0.37f, 0.38f, 0.39f, 0.98f, 0.04f, 1.37f)
                lineToRelative(-7.17f, 8.07f)
                arcToRelative(0.992f, 0.992f, 0f, false, true, -1.45f, 0.04f)
                lineTo(9.5f, 9.48f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                close()
                moveToRelative(1.41f, 6f)
                lineToRelative(5.3f, -5.3f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.41f, 0.41f, 1.07f, 0.39f, 1.45f, -0.04f)
                lineToRelative(7.17f, -8.07f)
                curveToRelative(0.35f, -0.39f, 0.33f, -0.99f, -0.04f, -1.37f)
                arcToRelative(1f, 1f, 0f, false, false, -1.45f, 0.04f)
                lineToRelative(-6.39f, 7.18f)
                lineToRelative(-3.29f, -3.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-6.09f, 6.1f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.09f, 0.09f)
                curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0f)
                close()
            }
        }.build()
        return _StackedLineChart!!
    }

@Suppress("ObjectPropertyName")
private var _StackedLineChart: ImageVector? = null

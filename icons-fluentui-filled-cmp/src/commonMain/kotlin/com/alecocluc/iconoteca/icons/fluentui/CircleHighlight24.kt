package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHighlight24: ImageVector
    get() {
        if (_CircleHighlight24 != null) {
            return _CircleHighlight24!!
        }
        _CircleHighlight24 = ImageVector.Builder(
            name = "CircleHighlight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.3f, 2.37f)
                curveToRelative(-0.47f, 0.13f, -0.93f, 0.3f, -1.37f, 0.5f)
                lineToRelative(3.85f, 3.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(6.55f, 3.61f)
                curveToRelative(-0.37f, 0.25f, -0.73f, 0.52f, -1.07f, 0.8f)
                lineToRelative(3.8f, 3.81f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-3.8f, -3.8f)
                curveToRelative(-0.3f, 0.34f, -0.56f, 0.7f, -0.8f, 1.07f)
                lineToRelative(4.16f, 4.17f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(2.86f, 7.93f)
                curveToRelative(-0.2f, 0.44f, -0.36f, 0.9f, -0.5f, 1.38f)
                lineToRelative(4.42f, 4.41f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(2.04f, 11.1f)
                arcToRelative(10.13f, 10.13f, 0f, false, false, 0f, 1.89f)
                lineToRelative(4.49f, 4.48f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.72f, -2.72f)
                arcTo(10f, 10f, 0f, true, false, 15.81f, 2.75f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-4.48f, -4.48f)
                arcToRelative(10.12f, 10.12f, 0f, false, false, -1.89f, -0.01f)
                lineToRelative(3.68f, 3.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(9.31f, 2.37f)
                close()
            }
        }.build()
        return _CircleHighlight24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHighlight24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleOff24: ImageVector
    get() {
        if (_CircleOff24 != null) {
            return _CircleOff24!!
        }
        _CircleOff24 = ImageVector.Builder(
            name = "CircleOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2.2f, -2.2f)
                arcToRelative(10f, 10f, 0f, false, true, -14.1f, -14.1f)
                lineToRelative(-2.2f, -2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 8.48f, 15.3f)
                lineTo(6.7f, 3.52f)
                arcTo(9.95f, 9.95f, 0f, false, true, 12f, 2f)
                close()
            }
        }.build()
        return _CircleOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOff24: ImageVector? = null

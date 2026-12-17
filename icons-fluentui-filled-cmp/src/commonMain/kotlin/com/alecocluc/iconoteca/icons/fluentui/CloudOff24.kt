package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudOff24: ImageVector
    get() {
        if (_CloudOff24 != null) {
            return _CloudOff24!!
        }
        _CloudOff24 = ImageVector.Builder(
            name = "CloudOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.63f, 4.63f)
                arcToRelative(5.96f, 5.96f, 0f, false, false, -0.77f, 2.1f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 19f)
                horizontalLineToRelative(11f)
                curveToRelative(0.14f, 0f, 0.28f, 0f, 0.42f, -0.02f)
                lineToRelative(2.8f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(22f, 14.5f)
                curveToRelative(0f, 1.2f, -0.47f, 2.28f, -1.23f, 3.09f)
                lineTo(9f, 5.81f)
                arcToRelative(6f, 6f, 0f, false, true, 8.93f, 4.21f)
                arcTo(4.5f, 4.5f, 0f, false, true, 22f, 14.5f)
                close()
            }
        }.build()
        return _CloudOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff24: ImageVector? = null

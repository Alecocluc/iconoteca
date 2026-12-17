package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudOff24: ImageVector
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
                moveTo(16.44f, 17.5f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(0.26f)
                curveToRelative(0.4f, 0f, 0.73f, -0.31f, 0.75f, -0.71f)
                curveToRelative(0.02f, -0.64f, 0.18f, -1.23f, 0.45f, -1.77f)
                lineToRelative(8.48f, 8.48f)
                close()
                moveToRelative(4.06f, -3f)
                curveToRelative(0f, 0.78f, -0.3f, 1.5f, -0.79f, 2.03f)
                lineToRelative(1.06f, 1.06f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, -2.85f, -7.57f)
                arcTo(6f, 6f, 0f, false, false, 8.99f, 5.8f)
                lineToRelative(1.11f, 1.1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.4f, 3.87f)
                curveToRelative(0.01f, 0.4f, 0.34f, 0.72f, 0.74f, 0.72f)
                horizontalLineToRelative(0.26f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                close()
            }
        }.build()
        return _CloudOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff24: ImageVector? = null

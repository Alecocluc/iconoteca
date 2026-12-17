package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudOff32: ImageVector
    get() {
        if (_CloudOff32 != null) {
            return _CloudOff32!!
        }
        _CloudOff32 = ImageVector.Builder(
            name = "CloudOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.57f, 24.99f)
                lineToRelative(4.72f, 4.72f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(6.58f, 6.57f)
                curveToRelative(-0.44f, 0.9f, -0.7f, 1.86f, -0.81f, 2.77f)
                curveTo(3.93f, 13.47f, 2f, 16.65f, 2f, 19f)
                arcToRelative(5.9f, 5.9f, 0f, false, false, 1.37f, 3.9f)
                curveTo(4.5f, 24.19f, 6.3f, 25f, 9f, 25f)
                horizontalLineToRelative(14f)
                lineToRelative(0.57f, -0.01f)
                close()
                moveToRelative(4.59f, -1.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.7f, 0.53f)
                lineTo(11.07f, 7.55f)
                arcTo(7.93f, 7.93f, 0f, false, true, 16f, 6f)
                curveToRelative(1.7f, 0f, 3.68f, 0.56f, 5.26f, 1.85f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, 2.7f, 5.2f)
                curveToRelative(1.37f, 0.17f, 2.7f, 0.69f, 3.78f, 1.51f)
                arcTo(5.55f, 5.55f, 0f, false, true, 30f, 19f)
                curveToRelative(0f, 1.75f, -0.58f, 3.3f, -1.84f, 4.4f)
                close()
            }
        }.build()
        return _CloudOff32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff32: ImageVector? = null

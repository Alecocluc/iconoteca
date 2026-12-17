package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Map24: ImageVector
    get() {
        if (_Map24 != null) {
            return _Map24!!
        }
        _Map24 = ImageVector.Builder(
            name = "Map24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.2f, 4f)
                horizontalLineToRelative(0.16f)
                lineToRelative(0.02f, 0.01f)
                curveToRelative(0.09f, 0.01f, 0.17f, 0.04f, 0.25f, 0.1f)
                lineToRelative(0.05f, 0.03f)
                lineToRelative(5.07f, 3.56f)
                lineToRelative(5.07f, -3.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.17f, 0.5f)
                lineToRelative(0.01f, 0.11f)
                verticalLineTo(15.4f)
                curveToRelative(0f, 0.2f, -0.09f, 0.4f, -0.24f, 0.54f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-5.5f, 3.87f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.83f, 0.02f)
                lineToRelative(-5.1f, -3.6f)
                lineToRelative(-5.07f, 3.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.17f, -0.5f)
                lineTo(3f, 19.24f)
                verticalLineTo(8.62f)
                curveToRelative(0f, -0.21f, 0.09f, -0.41f, 0.24f, -0.55f)
                lineTo(3.32f, 8f)
                lineToRelative(5.5f, -3.86f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0.2f, -0.1f)
                lineTo(9.14f, 4f)
                lineTo(9.2f, 4f)
                close()
                moveToRelative(10.3f, 2.2f)
                lineToRelative(-4f, 2.8f)
                verticalLineToRelative(8.8f)
                lineToRelative(4f, -2.8f)
                verticalLineTo(6.2f)
                close()
                moveToRelative(-11f, 0f)
                lineTo(4.5f, 9f)
                verticalLineToRelative(8.8f)
                lineToRelative(4f, -2.8f)
                verticalLineTo(6.2f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(15f)
                lineToRelative(4f, 2.8f)
                verticalLineTo(9f)
                lineToRelative(-4f, -2.8f)
                close()
            }
        }.build()
        return _Map24!!
    }

@Suppress("ObjectPropertyName")
private var _Map24: ImageVector? = null

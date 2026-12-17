package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Map24: ImageVector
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
                moveTo(8.5f, 4.36f)
                verticalLineToRelative(12.46f)
                lineToRelative(-4.32f, 3.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.17f, -0.5f)
                lineTo(3f, 19.24f)
                verticalLineTo(8.62f)
                curveToRelative(0f, -0.21f, 0.09f, -0.41f, 0.24f, -0.55f)
                lineTo(3.32f, 8f)
                lineTo(8.5f, 4.36f)
                close()
                moveToRelative(12.5f, 0.29f)
                verticalLineToRelative(10.73f)
                curveToRelative(0f, 0.21f, -0.09f, 0.41f, -0.24f, 0.55f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-5.18f, 3.64f)
                verticalLineTo(7.17f)
                lineToRelative(4.32f, -3.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.17f, 0.5f)
                close()
                moveToRelative(-11f, -0.3f)
                lineToRelative(4f, 2.82f)
                verticalLineToRelative(12.47f)
                lineToRelative(-4f, -2.82f)
                verticalLineTo(4.36f)
                close()
            }
        }.build()
        return _Map24!!
    }

@Suppress("ObjectPropertyName")
private var _Map24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Merge20: ImageVector
    get() {
        if (_Merge20 != null) {
            return _Merge20!!
        }
        _Merge20 = ImageVector.Builder(
            name = "Merge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.65f)
                curveToRelative(1f, 0f, 1.95f, 0.43f, 2.62f, 1.17f)
                lineToRelative(2.2f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.88f, 0.83f)
                horizontalLineToRelative(4.44f)
                lineToRelative(-3.64f, -3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(3.64f, -3.65f)
                horizontalLineToRelative(-4.44f)
                curveToRelative(-0.72f, 0f, -1.4f, 0.3f, -1.87f, 0.84f)
                lineToRelative(-2.21f, 2.49f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5.15f, 15f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.65f)
                curveToRelative(0.72f, 0f, 1.4f, -0.3f, 1.87f, -0.84f)
                lineToRelative(2.21f, -2.49f)
                curveToRelative(0.24f, -0.26f, 0.51f, -0.49f, 0.81f, -0.67f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.8f, -0.67f)
                lineToRelative(-2.22f, -2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.15f, 6f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _Merge20!!
    }

@Suppress("ObjectPropertyName")
private var _Merge20: ImageVector? = null

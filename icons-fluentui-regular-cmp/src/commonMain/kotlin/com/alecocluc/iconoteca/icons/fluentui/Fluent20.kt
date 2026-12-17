package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Fluent20: ImageVector
    get() {
        if (_Fluent20 != null) {
            return _Fluent20!!
        }
        _Fluent20 = ImageVector.Builder(
            name = "Fluent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.28f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0f)
                lineToRelative(5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.9f)
                lineToRelative(-4.1f, 2.05f)
                lineToRelative(4.1f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.9f)
                lineTo(11f, 12.8f)
                verticalLineToRelative(4.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.43f)
                lineToRelative(-5f, -3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14.5f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.19f, 0.1f, -0.36f, 0.28f, -0.45f)
                lineToRelative(5f, -2.5f)
                close()
                moveTo(6f, 5.31f)
                verticalLineToRelative(8.9f)
                lineToRelative(4f, 2.4f)
                verticalLineToRelative(-3.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0.55f, -0.9f)
                lineTo(14.38f, 10f)
                lineToRelative(-4.1f, -2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.9f)
                lineTo(14.38f, 5f)
                lineTo(10.5f, 3.06f)
                lineTo(6f, 5.3f)
                close()
            }
        }.build()
        return _Fluent20!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent20: ImageVector? = null

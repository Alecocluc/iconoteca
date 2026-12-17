package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shield20: ImageVector
    get() {
        if (_Shield20 != null) {
            return _Shield20!!
        }
        _Shield20 = ImageVector.Builder(
            name = "Shield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.72f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0f)
                curveToRelative(1.94f, 1.3f, 4.03f, 2.1f, 6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, true, 17f, 5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 3.9f, -2.3f, 6.73f, -6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0f)
                curveTo(5.31f, 16.23f, 3f, 13.39f, 3f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, false, 6.3f, -2.42f)
                close()
                moveTo(9.6f, 3.35f)
                arcTo(15.97f, 15.97f, 0f, false, true, 4f, 5.43f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 3.4f, 1.97f, 5.86f, 6f, 7.46f)
                curveToRelative(4.03f, -1.6f, 6f, -4.07f, 6f, -7.46f)
                verticalLineTo(5.43f)
                arcToRelative(15.97f, 15.97f, 0f, false, true, -5.6f, -2.08f)
                lineTo(10f, 3.1f)
                lineToRelative(-0.4f, 0.25f)
                close()
            }
        }.build()
        return _Shield20!!
    }

@Suppress("ObjectPropertyName")
private var _Shield20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gas20: ImageVector
    get() {
        if (_Gas20 != null) {
            return _Gas20!!
        }
        _Gas20 = ImageVector.Builder(
            name = "Gas20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.08f, 2.22f)
                arcTo(0.5f, 0.5f, 0f, false, true, 11.5f, 2f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 14.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(0.41f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                curveToRelative(1.2f, 0f, 2.22f, 0.86f, 2.45f, 2f)
                horizontalLineToRelative(1.28f)
                lineToRelative(1.85f, -2.78f)
                close()
                moveTo(14f, 3f)
                horizontalLineToRelative(-2.23f)
                lineToRelative(-1.34f, 2f)
                horizontalLineToRelative(3.07f)
                curveToRelative(0.17f, 0f, 0.34f, 0.02f, 0.5f, 0.05f)
                verticalLineTo(3f)
                close()
                moveTo(6.5f, 6f)
                curveTo(5.67f, 6f, 5f, 6.67f, 5f, 7.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(6.35f, 2.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(10.71f, 11f)
                lineToRelative(2.14f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 11.71f)
                lineToRelative(-2.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(9.29f, 11f)
                lineTo(7.15f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 10.29f)
                lineToRelative(2.15f, -2.14f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _Gas20!!
    }

@Suppress("ObjectPropertyName")
private var _Gas20: ImageVector? = null

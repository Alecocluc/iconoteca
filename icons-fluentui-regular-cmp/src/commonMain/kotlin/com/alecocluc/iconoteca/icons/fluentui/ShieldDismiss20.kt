package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldDismiss20: ImageVector
    get() {
        if (_ShieldDismiss20 != null) {
            return _ShieldDismiss20!!
        }
        _ShieldDismiss20 = ImageVector.Builder(
            name = "ShieldDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.85f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(9.29f, 10f)
                lineToRelative(-2.14f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(10f, 10.71f)
                lineToRelative(2.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 10f)
                lineToRelative(2.14f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10f, 9.29f)
                lineTo(7.85f, 7.15f)
                close()
                moveToRelative(2.43f, -5.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 3.9f, 2.3f, 6.73f, 6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0f)
                curveTo(14.69f, 16.23f, 17f, 13.39f, 17f, 9.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, -2.42f)
                close()
                moveTo(4f, 5.43f)
                arcToRelative(15.97f, 15.97f, 0f, false, false, 5.6f, -2.08f)
                lineToRelative(0.4f, -0.25f)
                lineToRelative(0.4f, 0.25f)
                arcTo(15.97f, 15.97f, 0f, false, false, 16f, 5.43f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 3.4f, -1.97f, 5.86f, -6f, 7.46f)
                curveToRelative(-4.03f, -1.6f, -6f, -4.07f, -6f, -7.46f)
                verticalLineTo(5.43f)
                close()
            }
        }.build()
        return _ShieldDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldDismiss20: ImageVector? = null

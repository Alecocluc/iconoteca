package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabShieldDismiss20: ImageVector
    get() {
        if (_TabShieldDismiss20 != null) {
            return _TabShieldDismiss20!!
        }
        _TabShieldDismiss20 = ImageVector.Builder(
            name = "TabShieldDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(2.73f)
                curveToRelative(-0.34f, -0.2f, -0.67f, -0.46f, -1f, -0.8f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5.32f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 0.71f, 1f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(15.6f, 4.17f)
                curveToRelative(-1.22f, 0f, -2.32f, -0.51f, -3.32f, -1.55f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, -0.56f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.32f, 1.55f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(2.75f)
                curveToRelative(0.08f, 2.55f, 1.4f, 4.29f, 3.87f, 5.15f)
                curveToRelative(0.09f, 0.03f, 0.17f, 0.03f, 0.26f, 0f)
                curveToRelative(2.56f, -0.89f, 3.87f, -2.71f, 3.87f, -5.4f)
                verticalLineToRelative(-2.57f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.34f)
                close()
                moveToRelative(-4.96f, 1.44f)
                lineTo(15f, 12.47f)
                lineToRelative(1.35f, -1.36f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, 0.54f, 0.54f)
                lineTo(15.53f, 13f)
                lineToRelative(1.36f, 1.35f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, -0.54f, 0.54f)
                lineTo(15f, 13.53f)
                lineToRelative(-1.35f, 1.36f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, -0.54f, -0.54f)
                lineTo(14.47f, 13f)
                lineToRelative(-1.36f, -1.36f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, 0.53f, -0.53f)
                close()
            }
        }.build()
        return _TabShieldDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _TabShieldDismiss20: ImageVector? = null

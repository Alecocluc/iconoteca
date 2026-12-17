package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabShieldDismiss20: ImageVector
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
                arcToRelative(1.4f, 1.4f, 0f, false, false, -0.5f, -0.34f)
                verticalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.07f)
                arcToRelative(5.8f, 5.8f, 0f, false, false, 0.96f, 1.5f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(12.28f, 2.62f)
                curveToRelative(1f, 1.04f, 2.1f, 1.55f, 3.32f, 1.55f)
                curveToRelative(0.2f, 0f, 0.36f, 0.14f, 0.4f, 0.34f)
                verticalLineToRelative(2.57f)
                curveToRelative(0f, 2.69f, -1.31f, 4.51f, -3.87f, 5.4f)
                arcToRelative(0.39f, 0.39f, 0f, false, true, -0.26f, 0f)
                curveToRelative(-2.48f, -0.86f, -3.79f, -2.6f, -3.87f, -5.15f)
                verticalLineToRelative(-2.75f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, 0.4f, -0.41f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.32f, -1.55f)
                arcToRelative(0.39f, 0.39f, 0f, false, true, 0.56f, 0f)
                close()
                moveTo(15f, 12.47f)
                lineToRelative(-1.36f, -1.36f)
                arcToRelative(0.38f, 0.38f, 0f, false, false, -0.53f, 0.53f)
                lineTo(14.47f, 13f)
                lineToRelative(-1.36f, 1.35f)
                arcToRelative(0.38f, 0.38f, 0f, false, false, 0.54f, 0.54f)
                lineTo(15f, 13.53f)
                lineToRelative(1.35f, 1.36f)
                arcToRelative(0.38f, 0.38f, 0f, false, false, 0.54f, -0.54f)
                lineTo(15.53f, 13f)
                lineToRelative(1.36f, -1.36f)
                arcToRelative(0.38f, 0.38f, 0f, false, false, -0.54f, -0.53f)
                lineTo(15f, 12.47f)
                close()
            }
        }.build()
        return _TabShieldDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _TabShieldDismiss20: ImageVector? = null

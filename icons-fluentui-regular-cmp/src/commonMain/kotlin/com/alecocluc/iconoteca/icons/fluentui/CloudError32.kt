package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudError32: ImageVector
    get() {
        if (_CloudError32 != null) {
            return _CloudError32!!
        }
        _CloudError32 = ImageVector.Builder(
            name = "CloudError32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 11f)
                curveToRelative(0f, -1.3f, 0.44f, -2.82f, 1.4f, -4f)
                curveToRelative(0.93f, -1.13f, 2.4f, -2f, 4.6f, -2f)
                curveToRelative(1.3f, 0f, 2.82f, 0.44f, 4f, 1.4f)
                curveToRelative(1.13f, 0.93f, 2f, 2.4f, 2f, 4.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(1.3f, 0f, 2.58f, 0.42f, 3.51f, 1.15f)
                curveToRelative(0.74f, 0.57f, 1.25f, 1.3f, 1.42f, 2.18f)
                curveToRelative(0.75f, 0.56f, 1.4f, 1.24f, 1.95f, 2.01f)
                curveToRelative(0.08f, -0.43f, 0.12f, -0.88f, 0.12f, -1.34f)
                curveToRelative(0f, -1.89f, -0.94f, -3.41f, -2.26f, -4.44f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, -3.78f, -1.5f)
                arcToRelative(7.46f, 7.46f, 0f, false, false, -2.7f, -5.2f)
                arcTo(8.46f, 8.46f, 0f, false, false, 16f, 3f)
                arcToRelative(7.64f, 7.64f, 0f, false, false, -6.15f, 2.74f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, -1.8f, 4.3f)
                curveTo(3.94f, 10.48f, 2f, 13.65f, 2f, 16f)
                arcToRelative(5.9f, 5.9f, 0f, false, false, 1.37f, 3.9f)
                curveTo(4.48f, 21.19f, 6.3f, 22f, 9f, 22f)
                horizontalLineToRelative(4.51f)
                curveToRelative(0.04f, -0.69f, 0.16f, -1.36f, 0.34f, -2f)
                horizontalLineTo(9f)
                curveToRelative(-2.3f, 0f, -3.48f, -0.68f, -4.12f, -1.4f)
                arcTo(3.91f, 3.91f, 0f, false, true, 4f, 16f)
                curveToRelative(0f, -1.47f, 1.38f, -4f, 5f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(20f, 11.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
                moveToRelative(-6.75f, -4.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(0.25f, 8.25f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _CloudError32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudError32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudError28: ImageVector
    get() {
        if (_CloudError28 != null) {
            return _CloudError28!!
        }
        _CloudError28 = ImageVector.Builder(
            name = "CloudError28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.5f, 5.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.72f)
                horizontalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(4.57f)
                arcToRelative(7.57f, 7.57f, 0f, false, false, -0.05f, 1.5f)
                horizontalLineTo(7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.43f, -10.98f)
                arcToRelative(7f, 7f, 0f, false, true, 13.86f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.96f, 6.56f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, -1.44f, -1.71f)
                arcToRelative(4f, 4f, 0f, false, false, -3.95f, -3.37f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.72f)
                arcTo(5.5f, 5.5f, 0f, false, false, 14f, 4.5f)
                close()
                moveToRelative(12f, 15f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveTo(19.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 7.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, -1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, 1.25f)
                close()
            }
        }.build()
        return _CloudError28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudError28: ImageVector? = null

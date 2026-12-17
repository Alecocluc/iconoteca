package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudError28: ImageVector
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
                moveTo(14f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 20f)
                horizontalLineToRelative(4.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 13.88f, -4.42f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, -4.97f, -6.56f)
                arcTo(7f, 7f, 0f, false, false, 14f, 3f)
                close()
                moveToRelative(12f, 16.5f)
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

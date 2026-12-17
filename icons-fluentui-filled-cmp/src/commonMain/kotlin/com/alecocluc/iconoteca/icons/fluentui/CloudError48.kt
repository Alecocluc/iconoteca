package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudError48: ImageVector
    get() {
        if (_CloudError48 != null) {
            return _CloudError48!!
        }
        _CloudError48 = ImageVector.Builder(
            name = "CloudError48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6f)
                arcToRelative(12f, 12f, 0f, false, false, -11.96f, 11f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineTo(21f)
                arcToRelative(13f, 13f, 0f, false, true, 23.89f, -7.1f)
                arcTo(8.5f, 8.5f, 0f, false, false, 36.5f, 17f)
                horizontalLineToRelative(-0.54f)
                arcTo(12f, 12f, 0f, false, false, 24f, 6f)
                close()
                moveToRelative(21f, 28f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-10f, -6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(-1f, 13.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _CloudError48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudError48: ImageVector? = null

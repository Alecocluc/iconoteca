package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudBeaker28: ImageVector
    get() {
        if (_CloudBeaker28 != null) {
            return _CloudBeaker28!!
        }
        _CloudBeaker28 = ImageVector.Builder(
            name = "CloudBeaker28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(7.55f)
                lineToRelative(1.82f, -3.2f)
                arcToRelative(1f, 1f, 0f, false, false, 0.13f, -0.49f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                horizontalLineTo(21f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, -7f, -7f)
                close()
                moveToRelative(2.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(3.81f)
                arcToRelative(2f, 2f, 0f, false, true, -0.26f, 1f)
                lineToRelative(-0.68f, 1.19f)
                horizontalLineToRelative(6.89f)
                lineToRelative(-0.69f, -1.2f)
                arcToRelative(2f, 2f, 0f, false, true, -0.26f, -1f)
                verticalLineToRelative(-3.8f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(15.2f, 23.76f)
                lineToRelative(1f, -1.76f)
                horizontalLineToRelative(8.6f)
                lineToRelative(1f, 1.76f)
                arcTo(1.5f, 1.5f, 0f, false, true, 24.5f, 26f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -2.24f)
                close()
            }
        }.build()
        return _CloudBeaker28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker28: ImageVector? = null

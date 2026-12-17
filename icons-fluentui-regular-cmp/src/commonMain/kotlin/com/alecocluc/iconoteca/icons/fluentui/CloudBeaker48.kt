package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudBeaker48: ImageVector
    get() {
        if (_CloudBeaker48 != null) {
            return _CloudBeaker48!!
        }
        _CloudBeaker48 = ImageVector.Builder(
            name = "CloudBeaker48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 21f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 18.88f, -1.5f)
                horizontalLineToRelative(2.53f)
                arcToRelative(12f, 12f, 0f, false, false, -23.87f, 0.5f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineToRelative(14.8f)
                lineToRelative(1.58f, -2.5f)
                horizontalLineTo(11.5f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.25f, -1.28f)
                verticalLineTo(21f)
                close()
                moveTo(29f, 22.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(40f)
                verticalLineToRelative(6.27f)
                arcToRelative(5f, 5f, 0f, false, false, 0.77f, 2.67f)
                lineToRelative(0.98f, 1.56f)
                horizontalLineToRelative(-11.5f)
                lineToRelative(0.98f, -1.56f)
                arcToRelative(5f, 5f, 0f, false, false, 0.77f, -2.67f)
                verticalLineTo(24f)
                horizontalLineToRelative(-1.75f)
                curveToRelative(-0.7f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(-0.02f, 13.75f)
                lineToRelative(-1.51f, 2.4f)
                arcTo(3f, 3f, 0f, false, false, 30f, 43.5f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, false, 2.53f, -4.6f)
                lineToRelative(-1.51f, -2.4f)
                horizontalLineTo(28.98f)
                close()
            }
        }.build()
        return _CloudBeaker48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudBeaker48: ImageVector? = null

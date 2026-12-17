package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudOff48: ImageVector
    get() {
        if (_CloudOff48 != null) {
            return _CloudOff48!!
        }
        _CloudOff48 = ImageVector.Builder(
            name = "CloudOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(35.23f, 37f)
                lineToRelative(6.64f, 6.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(9.1f, 9.1f)
                arcTo(11.92f, 11.92f, 0f, false, false, 12.04f, 20f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineToRelative(23.73f)
                close()
                moveToRelative(-2.5f, -2.5f)
                horizontalLineTo(11.5f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.25f, -1.28f)
                arcToRelative(9.59f, 9.59f, 0f, false, true, 0.83f, -4.12f)
                lineToRelative(17.4f, 17.4f)
                close()
                moveToRelative(12.27f, -6f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -4.44f, 7.47f)
                lineToRelative(-1.87f, -1.88f)
                arcTo(6f, 6f, 0f, false, false, 36.5f, 22.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, -1.28f)
                verticalLineTo(21f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -15.37f, -7.47f)
                lineToRelative(-1.78f, -1.78f)
                arcTo(12f, 12f, 0f, false, true, 35.95f, 20f)
                horizontalLineToRelative(0.55f)
                curveToRelative(4.7f, 0f, 8.5f, 3.8f, 8.5f, 8.5f)
                close()
            }
        }.build()
        return _CloudOff48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff48: ImageVector? = null

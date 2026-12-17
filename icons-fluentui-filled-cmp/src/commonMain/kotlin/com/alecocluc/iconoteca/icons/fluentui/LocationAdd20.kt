package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationAdd20: ImageVector
    get() {
        if (_LocationAdd20 != null) {
            return _LocationAdd20!!
        }
        _LocationAdd20 = ImageVector.Builder(
            name = "LocationAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.95f, 4.05f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 9.9f)
                lineToRelative(-1.13f, 1.12f)
                lineToRelative(-2.43f, 2.37f)
                arcToRelative(2f, 2f, 0f, false, true, -2.64f, 0.12f)
                lineToRelative(-0.14f, -0.12f)
                lineToRelative(-2.04f, -1.99f)
                lineToRelative(-1.52f, -1.5f)
                arcToRelative(7f, 7f, 0f, false, true, 9.9f, -9.9f)
                close()
                moveTo(10f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(5.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 5f)
                close()
            }
        }.build()
        return _LocationAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAdd20: ImageVector? = null

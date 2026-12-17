package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudWords48: ImageVector
    get() {
        if (_CloudWords48 != null) {
            return _CloudWords48!!
        }
        _CloudWords48 = ImageVector.Builder(
            name = "CloudWords48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 21f)
                arcToRelative(9.5f, 9.5f, 0f, true, true, 19f, 0.22f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.25f, 1.28f)
                horizontalLineToRelative(1.75f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineToRelative(-25f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.25f, -1.28f)
                verticalLineTo(21f)
                close()
                moveTo(24f, 9f)
                arcToRelative(12f, 12f, 0f, false, false, -11.96f, 11f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineToRelative(25f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                horizontalLineToRelative(-0.54f)
                arcTo(12f, 12f, 0f, false, false, 24f, 9f)
                close()
                moveToRelative(-3.75f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(10f, 28.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(17.25f, -1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _CloudWords48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords48: ImageVector? = null

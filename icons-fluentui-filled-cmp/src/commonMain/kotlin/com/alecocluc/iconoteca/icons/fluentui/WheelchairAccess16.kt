package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WheelchairAccess16: ImageVector
    get() {
        if (_WheelchairAccess16 != null) {
            return _WheelchairAccess16!!
        }
        _WheelchairAccess16 = ImageVector.Builder(
            name = "WheelchairAccess16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 7f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, 3.75f, 3.75f)
                arcTo(3.75f, 3.75f, 0f, true, true, 5.75f, 7f)
                close()
                moveTo(7f, 2.44f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0f)
                lineToRelative(2.55f, 1.45f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.95f, 0.56f)
                arcToRelative(1f, 1f, 0f, false, true, 0.26f, 1.5f)
                lineTo(10.05f, 8f)
                horizontalLineTo(13.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.84f, 1.28f)
                lineToRelative(-1f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.92f, -0.56f)
                lineToRelative(0.63f, -2.22f)
                horizontalLineToRelative(-1.23f)
                arcToRelative(4.76f, 4.76f, 0f, false, false, -3.03f, -3.7f)
                lineToRelative(1.1f, -1.28f)
                lineToRelative(-0.9f, -0.5f)
                lineToRelative(-0.96f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.28f, -1.54f)
                lineToRelative(1.5f, -1.25f)
                lineToRelative(0.13f, -0.09f)
                close()
                moveTo(12.5f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _WheelchairAccess16!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairAccess16: ImageVector? = null

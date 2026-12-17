package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendClock20: ImageVector
    get() {
        if (_SendClock20 != null) {
            return _SendClock20!!
        }
        _SendClock20 = ImageVector.Builder(
            name = "SendClock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.72f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.58f)
                lineToRelative(1.5f, 5.62f)
                curveToRelative(0.05f, 0.19f, 0.2f, 0.33f, 0.4f, 0.36f)
                lineToRelative(6.85f, 1.14f)
                curveToRelative(0.28f, 0.05f, 0.28f, 0.45f, 0f, 0.5f)
                lineToRelative(-6.85f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.36f)
                lineToRelative(-1.5f, 5.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.58f)
                lineToRelative(6.33f, -3.16f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17.2f, 9.7f)
                lineToRelative(0.52f, -0.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-15f, -7.5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(14.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _SendClock20!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendClock24: ImageVector
    get() {
        if (_SendClock24 != null) {
            return _SendClock24!!
        }
        _SendClock24 = ImageVector.Builder(
            name = "SendClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.28f, 13.45f)
                lineToRelative(7.53f, -1.25f)
                arcToRelative(0.2f, 0.2f, 0f, false, false, 0f, -0.4f)
                lineToRelative(-7.53f, -1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.32f)
                lineTo(2.3f, 3.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, -0.94f)
                lineToRelative(18f, 9f)
                curveToRelative(0.45f, 0.22f, 0.53f, 0.77f, 0.27f, 1.12f)
                arcTo(6.5f, 6.5f, 0f, false, false, 11f, 17.83f)
                lineToRelative(-7.68f, 3.84f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.03f, -0.94f)
                lineToRelative(2.6f, -6.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, -0.32f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.5f, 14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _SendClock24!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock24: ImageVector? = null
